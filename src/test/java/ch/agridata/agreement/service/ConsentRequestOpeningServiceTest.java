package ch.agridata.agreement.service;

import static ch.agridata.agreement.dto.ConsentRequestChangeEnum.CREATED;
import static ch.agridata.agreement.dto.ConsentRequestChangeEnum.REOPENED;
import static ch.agridata.agreement.dto.ConsentRequestChangeEnum.EXISTING;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.GRANTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.LEGALLY_PERMITTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.OPENED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.WITHDRAWN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ch.agridata.agreement.dto.ConsentRequestOpenedDto;
import ch.agridata.agreement.mapper.ConsentRequestMapper;
import ch.agridata.agreement.mapper.ConsentRequestMapperImpl;
import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import ch.agridata.agreement.persistence.DataRequestDataProductEntity;
import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.agreement.persistence.DataRequestRepository;
import ch.agridata.agreement.service.ConsentRequestStateService.Actor;
import ch.agridata.common.exceptions.InvalidStateException;
import ch.agridata.common.security.AgridataSecurityIdentity;
import ch.agridata.product.api.DataProductApi;
import ch.agridata.product.dto.DataProductDto;
import ch.agridata.product.dto.FlowCodeEnum;
import ch.agridata.user.api.UserApi;
import ch.agridata.user.dto.BurDto;
import ch.agridata.user.dto.UidDto;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for {@link ConsentRequestOpeningService}. Business rules covered: opening is idempotent (missing consent requests are
 * created, withdrawn ones reopened, all others stay as they are), and the UID consent request is the parent of its BUR consent requests.
 * A plain UID consent request has its own state and is reopened directly; once BUR consent requests exist, its state is derived from them
 * by the sync and it is never reopened directly.
 *
 * @CommentLastReviewed 2026-12-15
 */
@ExtendWith(MockitoExtension.class)
class ConsentRequestOpeningServiceTest {

  static final String CONSUMER_UID = "CHE000000001";
  static final String UID1 = "uid1";
  static final String UID2 = "uid2";
  static final String UID3 = "uid3";
  static final String BUR1 = "A99910001";
  static final String BUR2 = "A99910002";
  static final LocalDateTime RELATION_SINCE_1 = LocalDateTime.of(2020, 1, 1, 0, 0);
  static final LocalDateTime RELATION_SINCE_2 = LocalDateTime.of(2021, 6, 30, 12, 0);
  static final Instant NOW = Instant.parse("2026-07-01T10:00:00Z");
  @Spy
  private final ConsentRequestMapper consentRequestMapper = new ConsentRequestMapperImpl();
  @Mock
  private ConsentRequestRepository consentRequestRepository;
  @Mock
  private AgridataSecurityIdentity agridataSecurityIdentity;
  @Mock
  private UserApi userApi;
  @Mock
  private DataRequestRepository dataRequestRepository;
  @Mock
  private DataProductApi dataProductApi;
  @Mock
  private SessionFactory sessionFactory;
  @Mock
  private ConsentRequestSyncService consentRequestSyncService;
  @Mock
  private ConsentRequestStateService consentRequestStateService;
  @Mock
  private Clock clock;
  @InjectMocks
  private ConsentRequestOpeningService service;

  @BeforeEach
  void setup() {
    lenient().when(clock.getZone()).thenReturn(ZoneOffset.UTC);
    lenient().when(clock.instant()).thenReturn(NOW);
    lenient().when(sessionFactory.fromTransaction(any())).thenAnswer(invocation -> {
      Function<Object, Object> transactionFunction = invocation.getArgument(0);
      return transactionFunction.apply(null);
    });
  }

  @Test
  void givenActiveDataRequestAndAuthorizedUids_whenOpenConsentRequests_thenMissingConsentRequestsAreCreated() {
    // Given
    UUID dataProductId = UUID.randomUUID();
    UUID dataRequestId = UUID.randomUUID();
    String ktIdP = "test-kt-id-p";
    String agateLoginId = "test-agateLoginId";

    List<String> authorizedUids = List.of(UID1, UID2, UID3);
    List<UidDto> uidDtos = authorizedUids.stream().map(uid -> UidDto.builder().uid(uid).build()).toList();

    DataRequestEntity dataRequest = DataRequestEntity.builder()
        .id(dataRequestId)
        .stateCode(DataRequestEntity.DataRequestStateEnum.ACTIVE)
        .dataProducts(List.of(DataRequestDataProductEntity.builder().dataProductId(dataProductId).build()))
        .build();

    // uid2 already has an opened consent request
    ConsentRequestEntity existingConsentRequest = ConsentRequestEntity.builder()
        .dataProducerUid(UID2)
        .stateCode(OPENED)
        .build();

    UUID id1 = UUID.randomUUID();
    UUID id3 = UUID.randomUUID();

    when(dataRequestRepository.findByIdOptional(dataRequestId)).thenReturn(Optional.of(dataRequest));
    when(dataProductApi.getActiveProductsByIds(List.of(dataProductId)))
        .thenReturn(List.of(DataProductDto.builder().id(dataProductId).flowCode(FlowCodeEnum.UID_BASED_PRE_VALIDATION)
            .consentRequired(true).build()));
    when(agridataSecurityIdentity.getKtIdP()).thenReturn(ktIdP);
    when(agridataSecurityIdentity.getAgateLoginId()).thenReturn(agateLoginId);
    when(userApi.getAuthorizedUids(ktIdP, agateLoginId)).thenReturn(uidDtos);
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequestId, UID1)).thenReturn(List.of());
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequestId, UID2))
        .thenReturn(List.of(existingConsentRequest));
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequestId, UID3)).thenReturn(List.of());
    doAnswer(invocation -> {
      ConsentRequestEntity e = invocation.getArgument(0);
      switch (e.getDataProducerUid()) {
        case UID1 -> e.setId(id1);
        case UID3 -> e.setId(id3);
        default -> throw new NotFoundException();
      }
      return null;
    }).when(consentRequestRepository).persist(any(ConsentRequestEntity.class));

    // When
    List<ConsentRequestOpenedDto> result = service.openConsentRequestsAsCurrentProducer(dataRequestId, authorizedUids);

    // Then
    assertThat(result)
        .extracting(ConsentRequestOpenedDto::id, ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(id1, UID1, CREATED), tuple(null, UID2, EXISTING), tuple(id3, UID3, CREATED));
  }

  @Test
  void givenInactiveDataRequest_whenOpenConsentRequests_thenThrowInvalidStateException() {
    // Given
    UUID dataRequestId = UUID.randomUUID();
    DataRequestEntity inactiveDataRequest = DataRequestEntity.builder()
        .id(dataRequestId)
        .stateCode(DataRequestEntity.DataRequestStateEnum.DRAFT)
        .build();

    when(dataRequestRepository.findByIdOptional(dataRequestId)).thenReturn(Optional.of(inactiveDataRequest));
    when(userApi.getAuthorizedUids(any(), any())).thenReturn(List.of(UidDto.builder().uid("test").build()));

    // When & Then
    assertThatThrownBy(() -> service.openConsentRequestsAsCurrentProducer(dataRequestId, List.of("test")))
        .isInstanceOf(InvalidStateException.class)
        .hasMessageContaining(dataRequestId.toString());
  }

  @Test
  void givenNonExistentDataRequest_whenOpenConsentRequests_thenThrowNotFoundException() {
    // Given
    UUID dataRequestId = UUID.randomUUID();
    when(dataRequestRepository.findByIdOptional(dataRequestId)).thenReturn(Optional.empty());
    when(userApi.getAuthorizedUids(any(), any())).thenReturn(List.of(UidDto.builder().uid("test").build()));

    // When & Then
    assertThatThrownBy(() -> service.openConsentRequestsAsCurrentProducer(dataRequestId, List.of("test")))
        .isInstanceOf(NotFoundException.class)
        .hasMessage(dataRequestId.toString());
  }

  @Test
  void givenNoAccessToUid_whenOpenConsentRequests_thenThrowForbiddenExceptionBeforeAnyLookup() {
    // Given
    UUID dataRequestId = UUID.randomUUID();

    when(userApi.getAuthorizedUids(any(), any())).thenReturn(List.of(UidDto.builder().uid(UID1).build()));

    // When & Then
    assertThatThrownBy(() -> service.openConsentRequestsAsCurrentProducer(dataRequestId, List.of(UID1, "testuid")))
        .isInstanceOf(ForbiddenException.class)
        .hasMessageContaining("testuid");

    verify(dataRequestRepository, never()).findByIdOptional(any());
    verify(consentRequestRepository, never()).persist(any(ConsentRequestEntity.class));
    verify(userApi, never()).getAuthorizedBurs(anyString());
  }

  @Test
  void givenDataRequestWithoutBurProducts_whenOpenConsentRequests_thenOnlyUidConsentRequestIsCreated() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.UID_BASED_PRE_VALIDATION);
    givenAuthorizedProducer(dataRequest);

    // When
    service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(persistedConsentRequests()).singleElement().satisfies(consentRequest -> {
      assertThat(consentRequest.getDataProducerUid()).isEqualTo(UID1);
      assertThat(consentRequest.getDataProducerBur()).isNull();
      assertThat(consentRequest.getStateCode()).isEqualTo(OPENED);
      assertThat(consentRequest.getRequestDate()).isEqualTo(LocalDateTime.of(2026, 7, 1, 10, 0));
    });
    verify(userApi, never()).getAuthorizedBurs(anyString());
  }

  @ParameterizedTest
  @EnumSource(
      value = FlowCodeEnum.class, names = {
      "BUR_BASED_PRE_VALIDATION", "BUR_BASED_POST_VALIDATION", "UNBOUND_BUR_BASED_POST_VALIDATION"
  }
  )
  void givenDataRequestWithBurProduct_whenOpenConsentRequests_thenBurConsentRequestsAreCreated(FlowCodeEnum flowCode) {
    // Given
    var dataRequest = activeDataRequestWithProduct(flowCode);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build(),
        BurDto.builder().uid(UID1).bur(BUR2).relationSince(RELATION_SINCE_2).build()
    ));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(result).hasSize(3)
        .allSatisfy(dto -> {
          assertThat(dto.dataProducerUid()).isEqualTo(UID1);
          assertThat(dto.change()).isEqualTo(CREATED);
        });

    assertThat(persistedConsentRequests()).hasSize(3);
    assertThat(persistedConsentRequests())
        .filteredOn(consentRequest -> consentRequest.getDataProducerBur() != null)
        .allSatisfy(consentRequest -> {
          assertThat(consentRequest.getDataProducerUid()).isEqualTo(UID1);
          assertThat(consentRequest.getUidBurRelationUntil()).isNull();
          assertThat(consentRequest.getStateCode()).isEqualTo(OPENED);
        })
        .extracting(ConsentRequestEntity::getDataProducerBur, ConsentRequestEntity::getUidBurRelationSince)
        .containsExactlyInAnyOrder(tuple(BUR1, RELATION_SINCE_1), tuple(BUR2, RELATION_SINCE_2));

    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1);
  }

  @Test
  void givenExistingBurConsentRequest_whenOpenConsentRequests_thenOnlyMissingBurIsCreated() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build(),
        BurDto.builder().uid(UID1).bur(BUR2).relationSince(RELATION_SINCE_2).build()
    ));
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(
            ConsentRequestEntity.builder().dataProducerUid(UID1).stateCode(OPENED).build(),
            ConsentRequestEntity.builder().dataProducerUid(UID1).dataProducerBur(BUR1).stateCode(OPENED).build()
        ));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(result)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, EXISTING), tuple(BUR1, EXISTING), tuple(BUR2, CREATED));
    assertThat(persistedConsentRequests()).singleElement().satisfies(consentRequest -> {
      assertThat(consentRequest.getDataProducerUid()).isEqualTo(UID1);
      assertThat(consentRequest.getDataProducerBur()).isEqualTo(BUR2);
      assertThat(consentRequest.getUidBurRelationSince()).isEqualTo(RELATION_SINCE_2);
    });
  }

  @Test
  void givenWithdrawnUidConsentRequest_whenOpenConsentRequests_thenConsentRequestIsReopened() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.UID_BASED_PRE_VALIDATION);
    givenAuthorizedProducer(dataRequest);
    var withdrawnConsentRequest = ConsentRequestEntity.builder()
        .id(UUID.randomUUID())
        .dataProducerUid(UID1)
        .stateCode(WITHDRAWN)
        .build();
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(withdrawnConsentRequest));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(result).singleElement().satisfies(opened -> {
      assertThat(opened.id()).isEqualTo(withdrawnConsentRequest.getId());
      assertThat(opened.change()).isEqualTo(REOPENED);
    });
    assertThat(persistedConsentRequests()).isEmpty();
    verify(consentRequestStateService).reopenWithdrawnConsentRequest(withdrawnConsentRequest, Actor.PRODUCER);
  }

  @Test
  void givenWithdrawnBurConsentRequest_whenOpenConsentRequests_thenOnlyWithdrawnConsentRequestIsReopened() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build(),
        BurDto.builder().uid(UID1).bur(BUR2).relationSince(RELATION_SINCE_2).build()
    ));
    var uidConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).stateCode(GRANTED).build();
    var grantedBurConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).dataProducerBur(BUR1).stateCode(GRANTED).build();
    var withdrawnBurConsentRequest =
        ConsentRequestEntity.builder().dataProducerUid(UID1).dataProducerBur(BUR2).stateCode(WITHDRAWN).build();
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(uidConsentRequest, grantedBurConsentRequest, withdrawnBurConsentRequest));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(result)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, EXISTING), tuple(BUR1, EXISTING), tuple(BUR2, REOPENED));
    assertThat(persistedConsentRequests()).isEmpty();
    verify(consentRequestStateService).reopenWithdrawnConsentRequest(withdrawnBurConsentRequest, Actor.PRODUCER);
    verify(consentRequestStateService, never()).reopenWithdrawnConsentRequest(grantedBurConsentRequest, Actor.PRODUCER);
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1);
  }

  @Test
  void givenWithdrawnUidAndBurConsentRequests_whenOpenConsentRequests_thenOnlyBurConsentRequestsAreReopenedDirectly() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build()
    ));
    var uidConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).stateCode(WITHDRAWN).build();
    var burConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).dataProducerBur(BUR1).stateCode(WITHDRAWN).build();
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(uidConsentRequest, burConsentRequest));

    // The sync derives OPENED from the reopened BUR consent request and reports that the UID consent request was WITHDRAWN before
    when(consentRequestSyncService.syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1))
        .thenReturn(Optional.of(WITHDRAWN));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    // Once BUR consent requests exist, the UID consent request is never reopened directly: the sync reopens it, and the response still
    // reports it as REOPENED
    verify(consentRequestStateService).reopenWithdrawnConsentRequest(burConsentRequest, Actor.PRODUCER);
    verify(consentRequestStateService, never()).reopenWithdrawnConsentRequest(uidConsentRequest, Actor.PRODUCER);
    assertThat(result)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, REOPENED), tuple(BUR1, REOPENED));
  }

  @Test
  void givenSyncChangesUidStateNotFromWithdrawn_whenOpenConsentRequests_thenUidConsentRequestIsReportedExisting() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build()
    ));
    // A plain, granted UID consent request gets its first BUR consent request
    var uidConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).stateCode(GRANTED).build();
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(uidConsentRequest));
    // From now on the BUR decides: the sync moves the UID consent request from GRANTED to OPENED
    when(consentRequestSyncService.syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1))
        .thenReturn(Optional.of(GRANTED));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    // The change only tells how a consent request was opened; a granted one was open already, so it is not reported as reopened
    assertThat(result)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, EXISTING), tuple(BUR1, CREATED));
  }

  @Test
  void givenProducerWithTwoBurs_whenConsumerOpensConsentRequestsForBurs_thenUidFirstAndBursInGivenOrderWithAgisRelation() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenConsumerOwnsDataRequest(dataRequest);
    // AGIS lists the BURs in a different order than the consumer
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build(),
        BurDto.builder().uid(UID1).bur(BUR2).relationSince(RELATION_SINCE_2).build()
    ));

    // When
    var result = service.openConsentRequestsAsCurrentConsumer(dataRequest.getId(), UID1, List.of(BUR2, BUR1, BUR2));

    // Then
    // The parent UID consent request comes first, then each BUR once, in the order the consumer provided them
    assertThat(result)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, CREATED), tuple(BUR2, CREATED), tuple(BUR1, CREATED));
    // The relation start comes from AGIS, so the consent request ends when the farm changes its owner
    assertThat(persistedConsentRequests())
        .extracting(ConsentRequestEntity::getDataProducerBur, ConsentRequestEntity::getUidBurRelationSince)
        .containsExactly(tuple(null, null), tuple(BUR2, RELATION_SINCE_2), tuple(BUR1, RELATION_SINCE_1));
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1);
  }

  @Test
  void givenPlainWithdrawnUidConsentRequest_whenConsumerOpensConsentRequestsWithoutBurs_thenUidIsReopenedDirectly() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenConsumerOwnsDataRequest(dataRequest);
    var uidConsentRequest = ConsentRequestEntity.builder().id(UUID.randomUUID()).dataProducerUid(UID1).stateCode(WITHDRAWN).build();
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(uidConsentRequest));

    // When
    var result = service.openConsentRequestsAsCurrentConsumer(dataRequest.getId(), UID1, List.of());

    // Then
    // Without BUR consent requests the UID consent request has its own state, so it is reopened directly and there is nothing to sync
    assertThat(result).singleElement().extracting(ConsentRequestOpenedDto::change).isEqualTo(REOPENED);
    verify(consentRequestStateService).reopenWithdrawnConsentRequest(uidConsentRequest, Actor.CONSUMER);
    verify(consentRequestSyncService, never()).syncUidConsentRequestStateWithBurConsentRequests(any(), anyString());
    verify(userApi, never()).getAuthorizedBurs(anyString());
  }

  @Test
  void givenExistingBurConsentRequest_whenConsumerOpensConsentRequestsWithoutBurs_thenWithdrawnUidIsNotReopenedDirectly() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenConsumerOwnsDataRequest(dataRequest);
    // The consumer withdrew the only farm, which rolled the UID consent request up to WITHDRAWN
    var uidConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).stateCode(WITHDRAWN).build();
    var burConsentRequest = ConsentRequestEntity.builder().dataProducerUid(UID1).dataProducerBur(BUR1).stateCode(WITHDRAWN).build();
    when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), UID1))
        .thenReturn(List.of(uidConsentRequest, burConsentRequest));

    // When
    var result = service.openConsentRequestsAsCurrentConsumer(dataRequest.getId(), UID1, List.of());

    // Then
    // Once a BUR consent request exists, its state decides the UID consent request forever; to reopen, the consumer must reopen a BUR
    assertThat(result).singleElement().extracting(ConsentRequestOpenedDto::change).isEqualTo(EXISTING);
    verify(consentRequestStateService, never()).reopenWithdrawnConsentRequest(any(), any());
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1);
  }

  @Test
  void givenDataRequestWithoutBurProducts_whenConsumerOpensConsentRequestsForBurs_thenThrowWithoutAgisLookup() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.UID_BASED_PRE_VALIDATION);
    givenConsumerOwnsDataRequest(dataRequest);

    // When & Then
    // BUR consent requests only make sense if at least one data product is delivered per farm
    assertThatThrownBy(() -> service.openConsentRequestsAsCurrentConsumer(dataRequest.getId(), UID1, List.of(BUR1)))
        .isInstanceOf(ValidationException.class);
    verify(userApi, never()).getAuthorizedBurs(anyString());
    verify(consentRequestRepository, never()).persist(any(ConsentRequestEntity.class));
  }

  @Test
  void givenBurNotBelongingToProducer_whenConsumerOpensConsentRequestsForIt_thenThrowAndNothingIsPersisted() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION);
    givenConsumerOwnsDataRequest(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build()
    ));

    // When & Then
    // A consumer may only ask for farms that belong to the data producer according to AGIS
    assertThatThrownBy(() -> service.openConsentRequestsAsCurrentConsumer(dataRequest.getId(), UID1, List.of(BUR1, BUR2)))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining(BUR2)
        .hasMessageNotContaining(BUR1);
    verify(consentRequestRepository, never()).persist(any(ConsentRequestEntity.class));
  }

  @Test
  void givenNoBursForUid_whenOpenConsentRequests_thenOnlyUidConsentRequestIsCreated() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_POST_VALIDATION);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of());

    // When
    service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(persistedConsentRequests()).singleElement()
        .satisfies(consentRequest -> assertThat(consentRequest.getDataProducerBur()).isNull());
  }

  @Test
  void givenDataRequestNotRequiringConsent_whenOpenConsentRequests_thenUidConsentRequestIsLegallyPermitted() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.UID_BASED_PRE_VALIDATION, false);
    givenAuthorizedProducer(dataRequest);

    // When
    service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(persistedConsentRequests()).singleElement().satisfies(consentRequest -> {
      assertThat(consentRequest.getDataProducerUid()).isEqualTo(UID1);
      assertThat(consentRequest.getDataProducerBur()).isNull();
      assertThat(consentRequest.getStateCode()).isEqualTo(LEGALLY_PERMITTED);
    });
    verify(userApi, never()).getAuthorizedBurs(anyString());
    verify(consentRequestSyncService, never()).syncUidConsentRequestStateWithBurConsentRequests(any(), anyString());
  }

  @Test
  void givenBurDataRequestNotRequiringConsent_whenOpenConsentRequests_thenAllConsentRequestsAreLegallyPermitted() {
    // Given
    var dataRequest = activeDataRequestWithProduct(FlowCodeEnum.BUR_BASED_PRE_VALIDATION, false);
    givenAuthorizedProducer(dataRequest);
    when(userApi.getAuthorizedBurs(UID1)).thenReturn(List.of(
        BurDto.builder().uid(UID1).bur(BUR1).relationSince(RELATION_SINCE_1).build(),
        BurDto.builder().uid(UID1).bur(BUR2).relationSince(RELATION_SINCE_2).build()
    ));

    // When
    var result = service.openConsentRequestsAsCurrentProducer(dataRequest.getId(), List.of(UID1));

    // Then
    assertThat(result).hasSize(3);
    assertThat(persistedConsentRequests()).hasSize(3)
        .allSatisfy(consentRequest -> {
          assertThat(consentRequest.getDataProducerUid()).isEqualTo(UID1);
          assertThat(consentRequest.getStateCode()).isEqualTo(LEGALLY_PERMITTED);
        });
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), UID1);
  }

  private DataRequestEntity activeDataRequestWithProduct(FlowCodeEnum flowCode) {
    return activeDataRequestWithProduct(flowCode, true);
  }

  private DataRequestEntity activeDataRequestWithProduct(FlowCodeEnum flowCode, boolean consentRequired) {
    var dataProductId = UUID.randomUUID();
    var dataProducts = new ArrayList<DataRequestDataProductEntity>();
    dataProducts.add(DataRequestDataProductEntity.builder().dataProductId(dataProductId).build());

    when(dataProductApi.getActiveProductsByIds(List.of(dataProductId)))
        .thenReturn(List.of(DataProductDto.builder().id(dataProductId).flowCode(flowCode).consentRequired(consentRequired).build()));

    return DataRequestEntity.builder()
        .id(UUID.randomUUID())
        .stateCode(DataRequestEntity.DataRequestStateEnum.ACTIVE)
        .dataProducts(dataProducts)
        .build();
  }

  private void givenAuthorizedProducer(DataRequestEntity dataRequest) {
    when(userApi.getAuthorizedUids(any(), any())).thenReturn(List.of(UidDto.builder().uid(UID1).build()));
    when(dataRequestRepository.findByIdOptional(dataRequest.getId())).thenReturn(Optional.of(dataRequest));
  }

  private void givenConsumerOwnsDataRequest(DataRequestEntity dataRequest) {
    when(agridataSecurityIdentity.getUidOrElseThrow()).thenReturn(CONSUMER_UID);
    when(dataRequestRepository.findByIdAndDataConsumerUid(dataRequest.getId(), CONSUMER_UID)).thenReturn(Optional.of(dataRequest));
  }

  private List<ConsentRequestEntity> persistedConsentRequests() {
    var captor = ArgumentCaptor.forClass(ConsentRequestEntity.class);
    verify(consentRequestRepository, atLeast(0)).persist(captor.capture());
    return captor.getAllValues();
  }

}
