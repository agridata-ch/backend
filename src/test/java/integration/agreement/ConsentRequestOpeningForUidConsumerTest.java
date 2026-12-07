package integration.agreement;

import static ch.agridata.agreement.dto.ConsentRequestChangeEnum.CREATED;
import static ch.agridata.agreement.dto.ConsentRequestChangeEnum.REOPENED;
import static ch.agridata.agreement.dto.ConsentRequestChangeEnum.EXISTING;
import static integration.testutils.TestDataIdentifiers.DataRequest.FX54;
import static integration.testutils.TestDataIdentifiers.DataRequest.UG75;
import static integration.testutils.TestDataIdentifiers.DataRequest.ZH22;
import static integration.testutils.TestUserEnum.CONSUMER_BLV_1;
import static integration.testutils.TestUserEnum.CONSUMER_IP_SUISSE;
import static io.restassured.http.ContentType.JSON;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.ConsentRequestOpenedDto;
import ch.agridata.agreement.dto.OpenConsentRequestsForUidDto;
import ch.agridata.auditing.api.ActionEnum;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.Bur;
import integration.testutils.TestDataIdentifiers.Uid;
import integration.testutils.TestUserEnum;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Integration tests for opening the consent requests of a single data producer UID, and optionally its BURs, as the data consumer.
 *
 * @CommentLastReviewed 2026-12-09
 */
@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestOpeningForUidConsumerTest {
  private static final ObjectMapper MAPPER = new ObjectMapper();

  /**
   * Start date of a direct farm-to-person relation in the AGIS stubs, see {@code BurAuthorizationTest}.
   */
  private static final LocalDateTime RELATION_SINCE = LocalDateTime.of(2025, 12, 11, 8, 23, 31);

  /**
   * Start date of a parent-child relation in the AGIS stubs, see {@code BurAuthorizationTest}.
   */
  private static final LocalDateTime PARENT_RELATION_SINCE = LocalDateTime.of(2025, 12, 11, 8, 23, 32);

  private final EntityManager entityManager;
  private final Flyway flyway;

  @BeforeEach
  void setUp() {
    flyway.migrate();
  }

  @Test
  void givenConsumer_whenOpenConsentRequestsWithBurs_thenUidAndBurRowsCreated() throws JsonProcessingException {
    var openedConsentRequests = openAsBlv(
        UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode(), Bur.CODE_99920006.getCode())
    );

    assertThat(openedConsentRequests).hasSize(3)
        .extracting(ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactlyInAnyOrder(
            tuple(Uid.CHE102000001.name(), null, CREATED),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920004.getCode(), CREATED),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920006.getCode(), CREATED)
        );

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[1], row -> row[2], row -> row[3])
        .containsExactlyInAnyOrder(
            tuple(null, null, null),
            tuple(Bur.CODE_99920004.getCode(), RELATION_SINCE, null),
            tuple(Bur.CODE_99920006.getCode(), PARENT_RELATION_SINCE, null)
        );
  }

  @Test
  void givenConsumer_whenOpenConsentRequestsWithoutBurs_thenOnlyUidRowCreated() throws JsonProcessingException {
    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000002.name(), List.of());

    assertThat(openedConsentRequests).hasSize(1)
        .extracting(ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(Uid.CHE102000002.name(), null, CREATED));

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000002.name()))
        .extracting(row -> row[1])
        .containsExactly((Object) null);
  }

  @Test
  void givenSameCallRepeated_whenOpenConsentRequests_thenNothingChanges() throws JsonProcessingException {
    var burs = List.of(Bur.CODE_99920004.getCode(), Bur.CODE_99920006.getCode());
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), burs);

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), burs);

    assertThat(openedConsentRequests).hasSize(3)
        .extracting(ConsentRequestOpenedDto::change)
        .containsOnly(EXISTING);
    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).hasSize(3);
  }

  @ParameterizedTest
  @ValueSource(strings = {"", "{}", "{\"burs\": null}"})
  void givenBodyOrBursOmitted_whenOpenConsentRequests_thenOnlyUidRowCreated(String body) {
    List<ConsentRequestOpenedDto> openedConsentRequests = AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .contentType(JSON)
        .body(body)
        .when().put(openUrl(UG75.uuid(), Uid.CHE102000002.name()))
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(Uid.CHE102000002.name(), null, CREATED));
  }

  @Test
  void givenUidWithBursInAgis_whenOpenConsentRequestsWithoutBurs_thenOnlyUidRowCreated() throws JsonProcessingException {
    // CHE102000001 has BURs in AGIS, but without BURs in the request the plain UID logic applies.
    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of());

    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(Uid.CHE102000001.name(), null, CREATED));
    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[1])
        .containsExactly((Object) null);
  }

  @Test
  void givenMalformedUid_whenOpenConsentRequests_thenBadRequest() throws JsonProcessingException {
    putAs(CONSUMER_BLV_1, UG75.uuid(), "CHE-INVALID", List.of())
        .then().statusCode(400);
  }

  @Test
  void givenDuplicateBurs_whenOpenConsentRequests_thenSingleBurRowCreated() throws JsonProcessingException {
    var openedConsentRequests = openAsBlv(
        UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode(), Bur.CODE_99920004.getCode())
    );

    assertThat(openedConsentRequests).hasSize(2)
        .extracting(ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactlyInAnyOrder(
            tuple(Uid.CHE102000001.name(), null, CREATED),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920004.getCode(), CREATED)
        );

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name()))
        .filteredOn(row -> Bur.CODE_99920004.getCode().equals(row[1]))
        .hasSize(1);
  }

  @Test
  void givenExpiredBurConsentRequest_whenOpenConsentRequests_thenNewActiveRowIsAdded() throws JsonProcessingException {
    // Open a first BUR consent request and then expire it, so only a terminated row remains.
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));
    expireBurConsentRequest(UG75.uuid(), Uid.CHE102000001.name(), Bur.CODE_99920004.getCode());

    // The expired row must not block the request; a new active row is created next to it.
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name()))
        .filteredOn(row -> Bur.CODE_99920004.getCode().equals(row[1]))
        .extracting(row -> row[3])
        .containsExactlyInAnyOrder(null, LocalDateTime.of(2026, 1, 1, 0, 0));
  }

  @Test
  void givenActiveAndMissingBur_whenOpenConsentRequests_thenActiveStaysUnchangedAndMissingIsCreated() throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    var openedConsentRequests = openAsBlv(
        UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode(), Bur.CODE_99920006.getCode())
    );

    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactlyInAnyOrder(
            tuple(null, EXISTING),
            tuple(Bur.CODE_99920004.getCode(), EXISTING),
            tuple(Bur.CODE_99920006.getCode(), CREATED)
        );
  }

  @Test
  void givenGrantedBurConsentRequest_whenOpenConsentRequestsForSameBur_thenItStaysGranted() throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));
    setStates(UG75.uuid(), Uid.CHE102000001.name(), "GRANTED");

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    assertThat(openedConsentRequests).extracting(ConsentRequestOpenedDto::change).containsOnly(EXISTING);
    assertThat(consentRequestStates(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[1])
        .containsOnly("GRANTED");
  }

  @Test
  void givenWithdrawnBurConsentRequest_whenOpenConsentRequestsForSameBur_thenExistingRowIsReopened() throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));
    setStates(UG75.uuid(), Uid.CHE102000001.name(), "WITHDRAWN");

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    // The UID consent request is not reopened directly, but the sync derives OPENED from its reopened BUR consent request.
    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactlyInAnyOrder(tuple(null, REOPENED), tuple(Bur.CODE_99920004.getCode(), REOPENED));
    assertThat(consentRequestStates(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[0], row -> row[1])
        .containsExactlyInAnyOrder(
            tuple(null, "OPENED"),
            tuple(Bur.CODE_99920004.getCode(), "OPENED")
        );
    var reopenedId = openedConsentRequests.stream().filter(opened -> opened.dataProducerBur() != null).findFirst().orElseThrow().id();
    assertThat(auditActionsOf(reopenedId))
        .containsExactly(ActionEnum.CONSENT_REQUEST_REOPENED.name());
  }

  @Test
  void givenWithdrawnUidConsentRequestWithoutBurs_whenOpenConsentRequestsAgain_thenUidRowIsReopened() throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000002.name(), List.of());
    setStates(UG75.uuid(), Uid.CHE102000002.name(), "WITHDRAWN");

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000002.name(), List.of());

    // A plain UID consent request has its own state, so it is reopened directly
    assertThat(openedConsentRequests).extracting(ConsentRequestOpenedDto::change).containsExactly(REOPENED);
    assertThat(consentRequestStates(UG75.uuid(), Uid.CHE102000002.name()))
        .extracting(row -> row[0], row -> row[1])
        .containsExactly(tuple(null, "OPENED"));
  }

  @Test
  void givenWithdrawnBurConsentRequest_whenOpenConsentRequestsWithoutBurs_thenUidConsentRequestStaysWithdrawn()
      throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));
    setStates(UG75.uuid(), Uid.CHE102000001.name(), "WITHDRAWN");

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of());

    // Once a BUR consent request exists, the UID consent request's state is decided by its BURs forever. Asking for the UID alone
    // therefore cannot reopen it; the consumer has to reopen a farm instead.
    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, EXISTING));
    assertThat(consentRequestStates(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[0], row -> row[1])
        .containsExactlyInAnyOrder(
            tuple(null, "WITHDRAWN"),
            tuple(Bur.CODE_99920004.getCode(), "WITHDRAWN")
        );
  }

  @Test
  void givenWithdrawnPlainUidConsentRequest_whenOpenConsentRequestsWithBur_thenUidConsentRequestIsReopenedThroughBur()
      throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of());
    setStates(UG75.uuid(), Uid.CHE102000001.name(), "WITHDRAWN");

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    // Adding the first farm turns the plain UID consent request into a parent: the new OPENED BUR consent request reopens it via the
    // sync, and the response reports it as reopened
    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, REOPENED), tuple(Bur.CODE_99920004.getCode(), CREATED));
    assertThat(consentRequestStates(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[0], row -> row[1])
        .containsExactlyInAnyOrder(
            tuple(null, "OPENED"),
            tuple(Bur.CODE_99920004.getCode(), "OPENED")
        );
  }

  @Test
  void givenDeclinedUidConsentRequest_whenOpenConsentRequestsWithBurs_thenUidStateIsSyncedWithBurs() throws JsonProcessingException {
    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of());
    setStates(UG75.uuid(), Uid.CHE102000001.name(), "DECLINED");

    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    // Adding the first farm hands the decision to the BURs: the new BUR consent request is OPENED, so the UID consent request follows
    // it and its earlier decision is replaced. It was not withdrawn, so it is not reported as reopened.
    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(null, EXISTING), tuple(Bur.CODE_99920004.getCode(), CREATED));
    assertThat(consentRequestStates(UG75.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[0], row -> row[1])
        .containsExactlyInAnyOrder(
            tuple(null, "OPENED"),
            tuple(Bur.CODE_99920004.getCode(), "OPENED")
        );
  }

  @Test
  void givenBurNotBelongingToUid_whenOpenConsentRequests_thenBadRequestAndNothingCreated() throws JsonProcessingException {
    putAs(CONSUMER_BLV_1, UG75.uuid(), Uid.CHE102000001.name(), List.of("A00000000"))
        .then().statusCode(400);

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).isEmpty();
  }

  @Test
  void givenMixOfKnownAndUnknownBur_whenOpenConsentRequests_thenBadRequestAndNothingCreated() throws JsonProcessingException {
    // A99920004 belongs to the UID in the AGIS stubs, A00000000 does not.
    putAs(CONSUMER_BLV_1, UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode(), "A00000000"))
        .then().statusCode(400);

    // The BURs are validated before anything is persisted: neither the valid BUR nor the UID row must be created.
    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).isEmpty();
  }

  @Test
  void givenMalformedBur_whenOpenConsentRequests_thenBadRequestAndNothingCreated() throws JsonProcessingException {
    putAs(CONSUMER_BLV_1, UG75.uuid(), Uid.CHE102000001.name(), List.of("A-0000000"))
        .then().statusCode(400);

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).isEmpty();
  }

  @Test
  void givenDataRequestWithoutBurBasedProducts_whenOpenConsentRequestsWithBurs_thenBadRequestAndNothingCreated()
      throws JsonProcessingException {
    // ZH22 only contains UID-based data products.
    putAs(CONSUMER_BLV_1, ZH22.uuid(), Uid.CHE101000001.name(), List.of(Bur.CODE_99920004.getCode()))
        .then().statusCode(400);

    assertThat(consentRequestRows(ZH22.uuid(), Uid.CHE101000001.name())).isEmpty();
  }

  @ParameterizedTest
  @ValueSource(strings = {"ACTIVE", "PAUSED", "TERMINATION_PENDING"})
  void givenDataRequestStillProvidingData_whenOpenConsentRequests_thenConsentRequestCreated(String stateCode)
      throws JsonProcessingException {
    setDataRequestState(UG75.uuid(), stateCode);

    openAsBlv(UG75.uuid(), Uid.CHE102000001.name(), List.of());

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).hasSize(1);
  }

  @ParameterizedTest
  @ValueSource(strings = {"IN_REVIEW", "TERMINATED"})
  void givenNonActiveDataRequest_whenOpenConsentRequests_thenBadRequestAndNothingCreated(String stateCode)
      throws JsonProcessingException {
    setDataRequestState(UG75.uuid(), stateCode);

    putAs(CONSUMER_BLV_1, UG75.uuid(), Uid.CHE102000001.name(), List.of())
        .then().statusCode(400);

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).isEmpty();
  }

  @Test
  void givenExistingUidConsentRequest_whenOpenConsentRequests_thenUidRowIsNotCreatedAgain() throws JsonProcessingException {
    // The test data contains a GRANTED UID consent request for CHE101000001 on UG75.
    var openedConsentRequests = openAsBlv(UG75.uuid(), Uid.CHE101000001.name(), List.of());

    assertThat(openedConsentRequests)
        .extracting(ConsentRequestOpenedDto::dataProducerUid, ConsentRequestOpenedDto::dataProducerBur, ConsentRequestOpenedDto::change)
        .containsExactly(tuple(Uid.CHE101000001.name(), null, EXISTING));

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE101000001.name()))
        .filteredOn(row -> row[1] == null)
        .hasSize(1);
  }

  @Test
  void givenDataRequestWithoutConsentRequiredProducts_whenOpenConsentRequests_thenLegallyPermittedRowsCreated()
      throws JsonProcessingException {
    // All data products of FX54 have consent_required = false.
    openAsBlv(FX54.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()));

    assertThat(consentRequestStates(FX54.uuid(), Uid.CHE102000001.name()))
        .extracting(row -> row[0], row -> row[1])
        .containsExactlyInAnyOrder(
            tuple(null, "LEGALLY_PERMITTED"),
            tuple(Bur.CODE_99920004.getCode(), "LEGALLY_PERMITTED")
        );
  }

  @Test
  void givenDataRequestOfDifferentConsumer_whenOpenConsentRequests_thenNotFound() throws JsonProcessingException {
    // UG75 does not belong to the CONSUMER_IP_SUISSE test user.
    putAs(CONSUMER_IP_SUISSE, UG75.uuid(), Uid.CHE102000001.name(), List.of())
        .then().statusCode(404);
  }

  @Test
  void givenDataRequestOfDifferentConsumer_whenOpenConsentRequestsWithBurs_thenNotFoundAndNothingCreated()
      throws JsonProcessingException {
    // Ownership is verified before AGIS: a non-owner sending BURs must get 404, not a BUR-validation error, and persist nothing.
    putAs(CONSUMER_IP_SUISSE, UG75.uuid(), Uid.CHE102000001.name(), List.of(Bur.CODE_99920004.getCode()))
        .then().statusCode(404);

    assertThat(consentRequestRows(UG75.uuid(), Uid.CHE102000001.name())).isEmpty();
  }

  private List<ConsentRequestOpenedDto> openAsBlv(UUID dataRequestId, String uid, List<String> burs) throws JsonProcessingException {
    return putAs(CONSUMER_BLV_1, dataRequestId, uid, burs)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });
  }

  private Response putAs(TestUserEnum user, UUID dataRequestId, String uid, List<String> burs) throws JsonProcessingException {
    return AuthTestUtils.requestAs(user)
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(OpenConsentRequestsForUidDto.builder().burs(burs).build()))
        .when().put(openUrl(dataRequestId, uid));
  }

  private void setDataRequestState(UUID dataRequestId, String stateCode) {
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery("""
            UPDATE data_request SET state_code = :stateCode WHERE id = :dataRequestId
            """)
        .setParameter("stateCode", stateCode)
        .setParameter("dataRequestId", dataRequestId)
        .executeUpdate());
  }

  private void expireBurConsentRequest(UUID dataRequestId, String uid, String bur) {
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery("""
            UPDATE consent_request SET uid_bur_relation_until = :terminatedAt
            WHERE data_request_id = :dataRequestId AND data_producer_uid = :uid AND data_producer_bur = :bur
            """)
        .setParameter("terminatedAt", LocalDateTime.of(2026, 1, 1, 0, 0))
        .setParameter("dataRequestId", dataRequestId)
        .setParameter("uid", uid)
        .setParameter("bur", bur)
        .executeUpdate());
  }

  private void setStates(UUID dataRequestId, String uid, String stateCode) {
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery("""
            UPDATE consent_request SET state_code = :stateCode
            WHERE data_request_id = :dataRequestId AND data_producer_uid = :uid
            """)
        .setParameter("stateCode", stateCode)
        .setParameter("dataRequestId", dataRequestId)
        .setParameter("uid", uid)
        .executeUpdate());
  }

  @SuppressWarnings("unchecked")
  private List<Object[]> consentRequestRows(UUID dataRequestId, String uid) {
    return entityManager.createNativeQuery("""
            SELECT data_producer_uid, data_producer_bur, uid_bur_relation_since, uid_bur_relation_until
            FROM consent_request
            WHERE data_request_id = :dataRequestId AND archived = false AND data_producer_uid = :uid
            """)
        .setParameter("dataRequestId", dataRequestId)
        .setParameter("uid", uid)
        .getResultList();
  }

  @SuppressWarnings("unchecked")
  private List<Object[]> consentRequestStates(UUID dataRequestId, String uid) {
    return entityManager.createNativeQuery("""
            SELECT data_producer_bur, state_code
            FROM consent_request
            WHERE data_request_id = :dataRequestId AND archived = false AND data_producer_uid = :uid
            """)
        .setParameter("dataRequestId", dataRequestId)
        .setParameter("uid", uid)
        .getResultList();
  }

  @SuppressWarnings("unchecked")
  private List<String> auditActionsOf(UUID entityId) {
    return entityManager.createNativeQuery("SELECT action_code FROM audit_log WHERE entity_id = :entityId ORDER BY timestamp")
        .setParameter("entityId", entityId)
        .getResultList();
  }

  private static String openUrl(UUID dataRequestId, String uid) {
    return DataRequestController.PATH_V1 + "/" + dataRequestId + "/consent-requests/" + uid + "/open";
  }
}
