package ch.agridata.agreement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import ch.agridata.agreement.persistence.DataRequestEntity;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.narayana.jta.TransactionRunnerOptions;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ConsentRequestTerminatorTest {

  private static final int BATCH_SIZE = 1000;

  private static final UUID ID_1 = UUID.fromString("11111111-1111-1111-1111-111111111111");
  private static final UUID ID_2 = UUID.fromString("22222222-2222-2222-2222-222222222222");
  private static final UUID ID_3 = UUID.fromString("33333333-3333-3333-3333-333333333333");
  private static final UUID DATA_REQUEST_ID = UUID.fromString("44444444-4444-4444-4444-444444444444");

  private static final List<ConsentRequestRepository.BurUidPair> OWNERSHIP_PAIRS =
      List.of(new ConsentRequestRepository.BurUidPair("BUR1", "UID1"));
  private static final List<String> DELETED_BURS = List.of("BUR9");

  // ID_1 and ID_2 belong to the same producer of the data request
  private static final ConsentRequestEntity CONSENT_REQUEST_1 = consentRequest(ID_1, "BUR1", "UID1");
  private static final ConsentRequestEntity CONSENT_REQUEST_2 = consentRequest(ID_2, "BUR2", "UID1");
  private static final ConsentRequestEntity CONSENT_REQUEST_3 = consentRequest(ID_3, "BUR3", "UID3");

  @Mock
  private ConsentRequestRepository consentRequestRepository;
  @Mock
  private Clock clock;
  @Mock
  private AuditingService auditingService;
  @Mock
  private ConsentRequestSyncService consentRequestSyncService;
  @Mock
  private TransactionRunnerOptions transactionRunner;
  @Mock
  private PanacheQuery<ConsentRequestEntity> consentRequestQuery;
  @InjectMocks
  private ConsentRequestTerminator terminator;

  private MockedStatic<QuarkusTransaction> quarkusTransaction;

  @BeforeEach
  void setUp() {
    quarkusTransaction = mockStatic(QuarkusTransaction.class);
    quarkusTransaction.when(QuarkusTransaction::requiringNew).thenReturn(transactionRunner);
    when(transactionRunner.call(any())).thenAnswer(invocation -> {
      Callable<?> callable = invocation.getArgument(0);
      return callable.call();
    });
  }

  @AfterEach
  void tearDown() {
    quarkusTransaction.close();
  }

  @Test
  void givenOwnershipAndDeletionIdsWithDuplicates_whenTerminateFor_thenTerminatesGroupedByProducerAndSyncsEachProducerOnce() {
    var terminatedAt = stubClock();
    stubIdsToTerminate();
    stubTermination(List.of(ID_1, ID_2), terminatedAt, CONSENT_REQUEST_1, CONSENT_REQUEST_2);
    stubTermination(List.of(ID_3), terminatedAt, CONSENT_REQUEST_3);

    long terminated = terminator.terminateFor(OWNERSHIP_PAIRS, DELETED_BURS, BATCH_SIZE);

    assertThat(terminated).isEqualTo(3L);
    verify(auditingService).logConsentRequestTermination(ID_1);
    verify(auditingService).logConsentRequestTermination(ID_2);
    verify(auditingService).logConsentRequestTermination(ID_3);
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(DATA_REQUEST_ID, "UID1");
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(DATA_REQUEST_ID, "UID3");
  }

  @Test
  void givenSyncFailsForOneProducer_whenTerminateFor_thenOtherProducersAreStillTerminatedAndRunFails() {
    var terminatedAt = stubClock();
    stubIdsToTerminate();
    stubTermination(List.of(ID_1, ID_2), terminatedAt, CONSENT_REQUEST_1, CONSENT_REQUEST_2);
    stubTermination(List.of(ID_3), terminatedAt, CONSENT_REQUEST_3);
    lenient().doThrow(new IllegalStateException("simulated failure"))
        .when(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(DATA_REQUEST_ID, "UID1");

    assertThatThrownBy(() -> terminator.terminateFor(OWNERSHIP_PAIRS, DELETED_BURS, BATCH_SIZE))
        .isInstanceOf(IllegalStateException.class)
        .hasMessage("failed to terminate 2 of 3 consent requests, 1 terminated");

    verify(auditingService).logConsentRequestTermination(ID_3);
    verify(consentRequestSyncService).syncUidConsentRequestStateWithBurConsentRequests(DATA_REQUEST_ID, "UID3");
  }

  @Test
  void givenConsentRequestsAlreadyTerminated_whenTerminateFor_thenTheyAreNotCountedNorAuditedNorSynced() {
    var terminatedAt = stubClock();
    stubIdsToTerminate();
    when(consentRequestRepository.terminateByIdsReturningPairs(List.of(ID_1, ID_2), BATCH_SIZE, terminatedAt)).thenReturn(List.of());
    stubTermination(List.of(ID_3), terminatedAt, CONSENT_REQUEST_3);

    long terminated = terminator.terminateFor(OWNERSHIP_PAIRS, DELETED_BURS, BATCH_SIZE);

    assertThat(terminated).isEqualTo(1L);
    verify(auditingService, never()).logConsentRequestTermination(ID_1);
    verify(consentRequestSyncService, never()).syncUidConsentRequestStateWithBurConsentRequests(DATA_REQUEST_ID, "UID1");
  }

  @Test
  void givenNoIdsToTerminate_whenTerminateFor_thenDoesNotTerminateAndReturnsZero() {
    when(consentRequestRepository.findIdsToTerminateByChangedFarmOwnerships(OWNERSHIP_PAIRS))
        .thenReturn(List.of());
    when(consentRequestRepository.findIdsToTerminateByDataProducerBurs(DELETED_BURS, BATCH_SIZE))
        .thenReturn(List.of());

    long terminated = terminator.terminateFor(OWNERSHIP_PAIRS, DELETED_BURS, BATCH_SIZE);

    assertThat(terminated).isZero();

    verify(consentRequestRepository).findIdsToTerminateByChangedFarmOwnerships(OWNERSHIP_PAIRS);
    verify(consentRequestRepository).findIdsToTerminateByDataProducerBurs(DELETED_BURS, BATCH_SIZE);
    verify(consentRequestRepository, never()).terminateByIdsReturningPairs(any(), anyInt(), any());
    verifyNoInteractions(auditingService);
  }

  private LocalDateTime stubClock() {
    var zone = ZoneId.of("Europe/Zurich");
    var instant = Instant.parse("2026-02-19T10:15:30Z");
    when(clock.getZone()).thenReturn(zone);
    when(clock.instant()).thenReturn(instant);
    return LocalDateTime.ofInstant(instant, zone);
  }

  private void stubIdsToTerminate() {
    when(consentRequestRepository.findIdsToTerminateByChangedFarmOwnerships(OWNERSHIP_PAIRS))
        .thenReturn(List.of(ID_1, ID_2));
    when(consentRequestRepository.findIdsToTerminateByDataProducerBurs(DELETED_BURS, BATCH_SIZE))
        .thenReturn(List.of(ID_2, ID_3));
    when(consentRequestRepository.find("id in ?1", List.of(ID_1, ID_2, ID_3))).thenReturn(consentRequestQuery);
    when(consentRequestQuery.list()).thenReturn(List.of(CONSENT_REQUEST_1, CONSENT_REQUEST_2, CONSENT_REQUEST_3));
  }

  private void stubTermination(List<UUID> ids, LocalDateTime terminatedAt, ConsentRequestEntity... terminated) {
    when(consentRequestRepository.terminateByIdsReturningPairs(ids, BATCH_SIZE, terminatedAt)).thenReturn(List.of(terminated));
  }

  private static ConsentRequestEntity consentRequest(UUID id, String bur, String uid) {
    var dataRequest = DataRequestEntity.builder().id(DATA_REQUEST_ID).build();
    return ConsentRequestEntity.builder().id(id).dataProducerBur(bur).dataProducerUid(uid).dataRequest(dataRequest).build();
  }
}
