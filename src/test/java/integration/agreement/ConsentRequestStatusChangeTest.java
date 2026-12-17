package integration.agreement;

import static ch.agridata.agreement.dto.ConsentRequestStateEnum.DECLINED;
import static ch.agridata.agreement.dto.ConsentRequestStateEnum.GRANTED;
import static ch.agridata.agreement.dto.ConsentRequestStateEnum.OPENED;
import static ch.agridata.agreement.dto.ConsentRequestStateEnum.WITHDRAWN;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_DECISION_REVERTED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_DECLINED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_GRANTED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_REOPENED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_WITHDRAWN;
import static ch.agridata.auditing.api.EntityTypeEnum.CONSENT_REQUEST;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.CONSUMER_IP_SUISSE;
import static integration.testutils.TestUserEnum.PRODUCER_B;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import ch.agridata.agreement.controller.ConsentRequestController;
import ch.agridata.agreement.dto.ConsentRequestProducerViewDto;
import ch.agridata.agreement.dto.ConsentRequestStateEnum;
import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import integration.auditing.utils.AuditLogTestUtils;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.ConsentRequest;
import integration.testutils.TestDataLoader;
import integration.testutils.TestUserEnum;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import jakarta.ws.rs.NotFoundException;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestStatusChangeTest {

  private final AuditLogTestUtils auditLogTestUtils;
  private final ConsentRequestRepository consentRequestRepository;
  private final Flyway flyway;

  @BeforeEach
  void setUp() {
    flyway.migrate();
  }

  @Test
  void givenApplicationRunning_whenApiCalled_thenStatusOk() {
    AuthTestUtils.requestAs(PRODUCER_B).when().get(ConsentRequestController.PATH).then()
        .statusCode(200);
  }

  @Test
  void givenOpenedConsentRequest_whenUpdatedToGrantedAndUpdatedToDeclined_thenStatusOk() {
    var requestId = findConsentRequest(
        dto -> OPENED.equals(dto.stateCode()) && dto.lastStateChangeDate() == null).id();

    updateConsentRequestStatus(requestId, GRANTED, 204);
    updateConsentRequestStatus(requestId, DECLINED, 204);

    var updatedRequest = findConsentRequest(dto -> dto.id().equals(requestId));
    assertThat(updatedRequest.stateCode()).isEqualTo(DECLINED);
    assertThat(updatedRequest.lastStateChangeDate().toLocalDate()).isToday();
    assertThat(auditLogTestUtils.getLatestAuditLogEntry(1)).satisfies(log -> {
      assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
      assertThat(log.getEntityId()).isEqualTo(updatedRequest.id());
      assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_GRANTED.name());
    });
    assertThat(auditLogTestUtils.getLatestAuditLogEntry()).satisfies(log -> {
      assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
      assertThat(log.getEntityId()).isEqualTo(updatedRequest.id());
      assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_DECLINED.name());
    });
  }

  @Test
  void givenGrantedConsentRequest_whenUpdatedToOpened_thenErrorReturned() {
    // UID consent request without BUR consent requests, granted 10 days ago: reverting is only allowed within 30 seconds
    var requestId = ConsentRequest.SQ83_CHE102000002.uuid();

    updateConsentRequestStatus(requestId, OPENED, 400);
    assertThat(auditLogTestUtils.getLatestAuditLogEntry()).isNull();
  }

  @Test
  void givenOpenedConsentRequest_whenUpdatedToGrantedAndRevertedToOpened_thenStatusOk() {
    var requestId = findConsentRequest(
        dto -> OPENED.equals(dto.stateCode()) && dto.lastStateChangeDate() == null).id();

    updateConsentRequestStatus(requestId, GRANTED, 204);
    updateConsentRequestStatus(requestId, OPENED, 204);

    var updatedRequest = findConsentRequest(dto -> dto.id().equals(requestId));
    assertThat(updatedRequest.stateCode()).isEqualTo(OPENED);
    assertThat(updatedRequest.lastStateChangeDate().toLocalDate()).isToday();
    assertThat(auditLogTestUtils.getLatestAuditLogEntry(1)).satisfies(log -> {
      assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
      assertThat(log.getEntityId()).isEqualTo(updatedRequest.id());
      assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_GRANTED.name());
    });
    assertThat(auditLogTestUtils.getLatestAuditLogEntry()).satisfies(log -> {
      assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
      assertThat(log.getEntityId()).isEqualTo(updatedRequest.id());
      assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_DECISION_REVERTED.name());
    });
  }

  @Test
  void givenOwningConsumer_whenConsentRequestWithdrawn_thenStatusOk() {
    var requestId = ConsentRequest.JP09_CHE102000002.uuid();

    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, requestId, WITHDRAWN, 204);

    var updatedRequest = TestDataLoader.of(consentRequestRepository).load(requestId);
    assertThat(updatedRequest.getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.WITHDRAWN);
    assertThat(updatedRequest.getLastStateChangeDate().toLocalDate()).isToday();
    assertThat(auditLogTestUtils.getLatestAuditLogEntry()).satisfies(log -> {
      assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
      assertThat(log.getEntityId()).isEqualTo(requestId);
      assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_WITHDRAWN.name());
    });
  }

  @Test
  void givenOwningConsumer_whenLastActiveBurConsentRequestWithdrawn_thenUidConsentRequestWithdrawn() {
    // CHE101000001 also has a GRANTED BUR consent request (A99910006) whose UID-BUR relation has ended, which must be ignored
    var burRequestId = ConsentRequest.EN31_CHE101000001_A99910004.uuid();
    var uidRequestId = ConsentRequest.EN31_CHE101000001.uuid();
    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, ConsentRequest.EN31_CHE101000001_A99910002.uuid(), WITHDRAWN, 204);
    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, ConsentRequest.EN31_CHE101000001_A99910003.uuid(), WITHDRAWN, 204);

    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, burRequestId, WITHDRAWN, 204);

    var loader = TestDataLoader.of(consentRequestRepository);
    assertThat(loader.load(burRequestId).getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.WITHDRAWN);
    assertThat(loader.load(uidRequestId).getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.WITHDRAWN);
    assertThat(loader.load(ConsentRequest.EN31_CHE101000001_A99910006.uuid()).getStateCode())
        .isEqualTo(ConsentRequestEntity.StateEnum.GRANTED);
  }

  @ParameterizedTest
  @EnumSource(value = ConsentRequestStateEnum.class, names = {"GRANTED", "OPENED"})
  void givenWithdrawnConsentRequest_whenProducerUpdatesStatus_thenNotFound(ConsentRequestStateEnum newStatus) {
    var requestId = ConsentRequest.JP09_CHE102000002.uuid();
    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, requestId, WITHDRAWN, 204);

    // A withdrawn consent request is hidden from the producer, so the status endpoint must not find it either
    updateConsentRequestStatus(requestId, newStatus, 404);

    var unchangedRequest = TestDataLoader.of(consentRequestRepository).load(requestId);
    assertThat(unchangedRequest.getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.WITHDRAWN);
  }

  @Test
  void givenGrantedThenWithdrawnConsentRequest_whenProducerRevertsDecision_thenWithdrawalStands() {
    var requestId = ConsentRequest.JP09_CHE102000002.uuid();
    updateConsentRequestStatus(requestId, GRANTED, 204);
    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, requestId, WITHDRAWN, 204);

    // The producer's "undo" within the revert window must not reopen the consumer's withdrawal
    updateConsentRequestStatus(requestId, OPENED, 404);

    var unchangedRequest = TestDataLoader.of(consentRequestRepository).load(requestId);
    assertThat(unchangedRequest.getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.WITHDRAWN);
    assertThat(auditLogTestUtils.getLatestAuditLogEntry().getActionCode()).isEqualTo(CONSENT_REQUEST_WITHDRAWN.name());
  }

  @Test
  void givenWithdrawnConsentRequest_whenConsumerReopens_thenOpenedAndReopeningAuditLogged() {
    var requestId = ConsentRequest.JP09_CHE102000002.uuid();
    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, requestId, WITHDRAWN, 204);

    updateConsentRequestStatusAs(CONSUMER_BIO_SUISSE, requestId, OPENED, 204);

    assertReopened(requestId);
  }

  private void assertReopened(UUID requestId) {
    var reopenedRequest = TestDataLoader.of(consentRequestRepository).load(requestId);
    assertThat(reopenedRequest.getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.OPENED);
    assertThat(auditLogTestUtils.getLatestAuditLogEntry()).satisfies(log -> {
      assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
      assertThat(log.getEntityId()).isEqualTo(requestId);
      assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_REOPENED.name());
    });
  }

  @Test
  void givenOtherConsumer_whenConsentRequestWithdrawn_thenNotFound() {
    var requestId = ConsentRequest.JP09_CHE102000002.uuid();

    updateConsentRequestStatusAs(CONSUMER_IP_SUISSE, requestId, WITHDRAWN, 404);

    var unchangedRequest = TestDataLoader.of(consentRequestRepository).load(requestId);
    assertThat(unchangedRequest.getStateCode()).isEqualTo(ConsentRequestEntity.StateEnum.OPENED);
    assertThat(auditLogTestUtils.getLatestAuditLogEntry()).isNull();
  }

  private ConsentRequestProducerViewDto findConsentRequest(Predicate<ConsentRequestProducerViewDto> filter) {
    return AuthTestUtils.requestAs(PRODUCER_B).accept(ContentType.JSON).when()
        .get(ConsentRequestController.PATH).then().statusCode(200)
        .extract()
        .as(new TypeRef<List<ConsentRequestProducerViewDto>>() {
        }).stream().filter(filter).findFirst().orElseThrow(NotFoundException::new);
  }

  private void updateConsentRequestStatus(
      UUID id, ConsentRequestStateEnum newStatus,
      int expectedStatusCode
  ) {
    updateConsentRequestStatusAs(PRODUCER_B, id, newStatus, expectedStatusCode);
  }

  private void updateConsentRequestStatusAs(
      TestUserEnum user, UUID id, ConsentRequestStateEnum newStatus,
      int expectedStatusCode
  ) {
    AuthTestUtils.requestAs(user).contentType(ContentType.JSON)
        .body(String.format("\"%s\"", newStatus)).when()
        .put(ConsentRequestController.PATH + "/" + id + "/status")
        .then().statusCode(expectedStatusCode);
  }
}
