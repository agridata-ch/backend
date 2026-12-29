package ch.agridata.agreement.service;

import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.LEGALLY_PERMITTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.OPENED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.WITHDRAWN;
import static ch.agridata.common.utils.AuthenticationUtil.CONSUMER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PRODUCER_ROLE;

import ch.agridata.agreement.dto.ConsentRequestChangeEnum;
import ch.agridata.agreement.dto.ConsentRequestOpenedDto;
import ch.agridata.agreement.mapper.ConsentRequestMapper;
import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import ch.agridata.agreement.persistence.DataRequestDataProductEntity;
import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.agreement.persistence.DataRequestRepository;
import ch.agridata.agreement.service.ConsentRequestStateService.Actor;
import ch.agridata.common.exceptions.InvalidStateException;
import ch.agridata.common.exceptions.TechnicalException;
import ch.agridata.common.security.AgridataSecurityIdentity;
import ch.agridata.product.api.DataProductApi;
import ch.agridata.product.dto.DataProductDto;
import ch.agridata.user.api.UserApi;
import ch.agridata.user.dto.BurDto;
import ch.agridata.user.dto.UidDto;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;

/**
 * Opens consent requests: creates missing ones, reopens withdrawn ones and leaves all others as they are. Also creates the legally
 * permitted consent requests of consent-free data products.
 *
 * <p>The UID consent request is the parent of its BUR consent requests: opening a BUR consent request creates the UID consent request if
 * missing. Once BUR consent requests exist, the state of the UID consent request is derived from them by {@link ConsentRequestSyncService}
 * and never changed directly.
 *
 * @CommentLastReviewed 2026-12-15
 */

@ApplicationScoped
@RequiredArgsConstructor
public class ConsentRequestOpeningService {

  private final ConsentRequestRepository consentRequestRepository;
  private final ConsentRequestMapper consentRequestMapper;
  private final ConsentRequestSyncService consentRequestSyncService;
  private final ConsentRequestStateService consentRequestStateService;
  private final AgridataSecurityIdentity identity;
  private final UserApi userApi;
  private final DataRequestRepository dataRequestRepository;
  private final DataProductApi dataProductApi;
  private final SessionFactory sessionFactory;
  private final Clock clock;

  /**
   * Opens the consent requests of the given UIDs of the current producer for a data request, each with all its BURs in AGIS if the data
   * request contains at least one BUR-based data product. Either all UIDs are opened or none.
   */
  @RolesAllowed(PRODUCER_ROLE)
  public List<ConsentRequestOpenedDto> openConsentRequestsAsCurrentProducer(UUID dataRequestId, List<String> uids) {
    var distinctUids = uids.stream().distinct().toList();
    assertAllUidsAuthorized(distinctUids, getAuthorizedUidsAsCurrentProducer());

    // Two separate transactions, so no DB connection is held during the AGIS calls.
    var products = sessionFactory.fromTransaction(state -> loadProducts(loadActiveDataRequest(dataRequestId)));

    var bursByUid = new LinkedHashMap<String, List<BurDto>>();
    distinctUids.forEach(uid -> bursByUid.put(
        uid, DataProductDto.isAnyBurBased(products) ? userApi.getAuthorizedBurs(uid) : List.of()
    ));

    return sessionFactory.fromTransaction(state -> {
      var consentRequestState = resolveConsentRequestState(products);
      var dataRequest = loadActiveDataRequest(dataRequestId);

      var openedConsentRequests = new ArrayList<ConsentRequestOpenedDto>();
      bursByUid.forEach((uid, burs) -> openedConsentRequests.addAll(
          openConsentRequests(dataRequest, consentRequestState, uid, burs, Actor.PRODUCER)
      ));
      return openedConsentRequests;
    });
  }

  /**
   * Opens the consent requests of a single data producer UID for a data request owned by the current consumer.
   *
   * <p>BURs may only be provided if the data request contains at least one BUR-based data product. They are validated against the UID's
   * BURs in AGIS. For every provided BUR without an active consent request, a new one is created, even if a terminated one exists.
   */
  @RolesAllowed(CONSUMER_ROLE)
  public List<ConsentRequestOpenedDto> openConsentRequestsAsCurrentConsumer(UUID dataRequestId, String uid, List<String> burs) {
    var distinctBurs = burs.stream().distinct().toList();
    var consumerUid = identity.getUidOrElseThrow();

    // Two separate transactions, so no DB connection is held during the AGIS call in resolveBurs.
    var products = sessionFactory.fromTransaction(state -> loadProducts(loadActiveDataRequestOfConsumer(dataRequestId, consumerUid)));
    var resolvedBurs = resolveBurs(products, uid, distinctBurs);

    return sessionFactory.fromTransaction(state -> {
      var dataRequest = loadActiveDataRequestOfConsumer(dataRequestId, consumerUid);
      return openConsentRequests(dataRequest, resolveConsentRequestState(products), uid, resolvedBurs, Actor.CONSUMER);
    });
  }

  /**
   * Creates the legally permitted UID consent request and, if a BUR is given, the BUR consent request, unless they already exist. Existing
   * consent requests are never changed, not even withdrawn ones.
   */
  public void createLegallyPermittedConsentRequestIfMissing(
      UUID dataRequestId,
      String uid,
      String bur,
      LocalDateTime uidBurRelationSince
  ) {
    sessionFactory.inTransaction(session -> {
      var dataRequest = loadActiveDataRequest(dataRequestId);
      var existingConsentRequests = consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequestId, uid);
      createConsentRequestIfMissing(dataRequest, LEGALLY_PERMITTED, uid, null, null, existingConsentRequests);
      if (bur != null && uidBurRelationSince != null) {
        createConsentRequestIfMissing(dataRequest, LEGALLY_PERMITTED, uid, bur, uidBurRelationSince, existingConsentRequests);
      }
    });
  }

  /**
   * Opens the UID consent request and one BUR consent request per given BUR. The given BURs must be distinct.
   */
  private List<ConsentRequestOpenedDto> openConsentRequests(
      DataRequestEntity dataRequest,
      ConsentRequestEntity.StateEnum consentRequestState,
      String uid,
      List<BurDto> burs,
      Actor actor
  ) {
    var existingConsentRequests = consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequest.getId(), uid);
    var uidStateDerivedFromBurs = !burs.isEmpty() || existingConsentRequests.stream().anyMatch(ConsentRequestEntity::isBurConsentRequest);

    var openedConsentRequests = new ArrayList<ConsentRequestOpenedDto>();
    if (uidStateDerivedFromBurs) {
      openedConsentRequests.add(createConsentRequestIfMissing(dataRequest, consentRequestState, uid, null, null, existingConsentRequests));
    } else {
      openedConsentRequests.add(openConsentRequest(dataRequest, consentRequestState, uid, null, null, existingConsentRequests, actor));
    }
    burs.forEach(bur -> openedConsentRequests.add(openConsentRequest(
        dataRequest, consentRequestState, uid, bur.bur(), bur.relationSince(), existingConsentRequests, actor
    )));

    if (uidStateDerivedFromBurs) {
      var uidReopened = consentRequestSyncService.syncUidConsentRequestStateWithBurConsentRequests(dataRequest.getId(), uid)
          .filter(previousState -> previousState == WITHDRAWN)
          .isPresent();
      if (uidReopened) {
        openedConsentRequests.set(0, openedConsentRequests.getFirst().withChange(ConsentRequestChangeEnum.REOPENED));
      }
    }
    return openedConsentRequests;
  }

  /**
   * Reopens the matching consent request as {@code actor} if it is withdrawn, otherwise creates it if missing. Any other matching consent
   * request counts as open and stays as it is, a granted or declined one included.
   */
  private ConsentRequestOpenedDto openConsentRequest(
      DataRequestEntity dataRequest,
      ConsentRequestEntity.StateEnum consentRequestState,
      String uid,
      String bur,
      LocalDateTime uidBurRelationSince,
      List<ConsentRequestEntity> existingConsentRequests,
      Actor actor
  ) {
    var withdrawnConsentRequest = findMatchingConsentRequest(existingConsentRequests, bur)
        .filter(consentRequest -> consentRequest.getStateCode() == WITHDRAWN);
    if (withdrawnConsentRequest.isPresent()) {
      consentRequestStateService.reopenWithdrawnConsentRequest(withdrawnConsentRequest.get(), actor);
      return consentRequestMapper.toConsentRequestOpenedDto(withdrawnConsentRequest.get(), ConsentRequestChangeEnum.REOPENED);
    } else {
      return createConsentRequestIfMissing(dataRequest, consentRequestState, uid, bur, uidBurRelationSince, existingConsentRequests);
    }
  }

  /**
   * Creates the consent request for the given UID and BUR ({@code null} for the UID consent request) unless a matching one exists, which
   * then stays as it is.
   */
  private ConsentRequestOpenedDto createConsentRequestIfMissing(
      DataRequestEntity dataRequest,
      ConsentRequestEntity.StateEnum consentRequestState,
      String uid,
      String bur,
      LocalDateTime uidBurRelationSince,
      List<ConsentRequestEntity> existingConsentRequests
  ) {
    return findMatchingConsentRequest(existingConsentRequests, bur)
        .map(consentRequest -> consentRequestMapper.toConsentRequestOpenedDto(consentRequest, ConsentRequestChangeEnum.EXISTING))
        .orElseGet(() -> createConsentRequest(dataRequest, consentRequestState, uid, bur, uidBurRelationSince));
  }

  private ConsentRequestOpenedDto createConsentRequest(
      DataRequestEntity dataRequest,
      ConsentRequestEntity.StateEnum consentRequestState,
      String uid,
      String bur,
      LocalDateTime uidBurRelationSince
  ) {
    var consentRequestEntity = ConsentRequestEntity.builder()
        .requestDate(LocalDateTime.now(clock))
        .dataRequest(dataRequest)
        .dataProducerUid(uid)
        .dataProducerBur(bur)
        .uidBurRelationSince(uidBurRelationSince)
        .stateCode(consentRequestState)
        .build();
    consentRequestRepository.persist(consentRequestEntity);
    return consentRequestMapper.toConsentRequestOpenedDto(consentRequestEntity, ConsentRequestChangeEnum.CREATED);
  }

  private static Optional<ConsentRequestEntity> findMatchingConsentRequest(List<ConsentRequestEntity> consentRequests, String bur) {
    return consentRequests.stream()
        .filter(consentRequest -> Objects.equals(consentRequest.getDataProducerBur(), bur))
        .findAny();
  }

  /**
   * Resolves the provided, distinct BURs to their AGIS entries, in the order they were provided, and ensures each belongs to the UID. Must
   * only be called once access to the data request has been verified, so an unauthorized caller neither triggers the AGIS lookup nor
   * learns whether the BURs belong to the UID. When no BURs are provided, AGIS is not called.
   */
  private List<BurDto> resolveBurs(List<DataProductDto> products, String uid, List<String> burs) {
    if (burs.isEmpty()) {
      return List.of();
    }
    if (!DataProductDto.isAnyBurBased(products)) {
      throw new ValidationException("The data request has no BUR-based data products, so no burs may be provided.");
    }

    var agisBurByBur = userApi.getAuthorizedBurs(uid).stream()
        .collect(Collectors.toMap(BurDto::bur, Function.identity()));
    var unknownBurs = burs.stream()
        .filter(bur -> !agisBurByBur.containsKey(bur))
        .toList();
    if (!unknownBurs.isEmpty()) {
      throw new ValidationException("The following burs do not belong to uid " + uid + " according to AGIS: " + unknownBurs);
    }
    return burs.stream().map(agisBurByBur::get).toList();
  }

  private static ConsentRequestEntity.StateEnum resolveConsentRequestState(List<DataProductDto> products) {
    return products.stream().anyMatch(DataProductDto::consentRequired) ? OPENED : LEGALLY_PERMITTED;
  }

  private List<DataProductDto> loadProducts(DataRequestEntity dataRequest) {
    var dataProductIds = dataRequest.getDataProducts().stream()
        .map(DataRequestDataProductEntity::getDataProductId)
        .toList();
    var products = dataProductApi.getActiveProductsByIds(dataProductIds);
    if (products.isEmpty()) {
      throw new TechnicalException("DataRequest with id=" + dataRequest.getId() + " has no active data products.");
    }
    return products;
  }

  private DataRequestEntity loadActiveDataRequest(UUID dataRequestId) {
    var dataRequest = dataRequestRepository.findByIdOptional(dataRequestId)
        .orElseThrow(() -> new NotFoundException(dataRequestId.toString()));
    assertAllowedState(dataRequest);
    return dataRequest;
  }

  private DataRequestEntity loadActiveDataRequestOfConsumer(UUID dataRequestId, String consumerUid) {
    var dataRequest = dataRequestRepository.findByIdAndDataConsumerUid(dataRequestId, consumerUid)
        .orElseThrow(() -> new NotFoundException(dataRequestId.toString()));
    assertAllowedState(dataRequest);
    return dataRequest;
  }

  private void assertAllowedState(DataRequestEntity dataRequest) {
    if (!dataRequest.getStateCode().allowsConsentRequestChanges()) {
      throw new InvalidStateException(
          "Data request " + dataRequest.getId() + " must be ACTIVE, PAUSED or TERMINATION_PENDING to open a consent request.");
    }
  }

  private void assertAllUidsAuthorized(List<String> uids, List<String> authorizedUids) {
    var unauthorizedUids = uids.stream()
        .filter(uid -> !authorizedUids.contains(uid))
        .toList();

    if (!unauthorizedUids.isEmpty()) {
      throw new ForbiddenException(
          "Current user is not authorized to open consent requests for data producer uids: " + unauthorizedUids
      );
    }
  }

  private List<String> getAuthorizedUidsAsCurrentProducer() {
    return userApi.getAuthorizedUids(identity.getKtIdP(), identity.getAgateLoginId()).stream()
        .map(UidDto::uid)
        .toList();
  }
}
