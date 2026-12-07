package integration.agreement;

import static integration.testutils.TestDataIdentifiers.ConsentRequest.SQ83_CHE101000001;
import static integration.testutils.TestDataIdentifiers.ConsentRequest.SQ83_CHE102000002;
import static integration.testutils.TestDataIdentifiers.DataRequest.UG75;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.CONSUMER_BLV_1;
import static integration.testutils.TestUserEnum.PRODUCER_B;
import static io.restassured.http.ContentType.JSON;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.hamcrest.Matchers.equalTo;

import ch.agridata.agreement.controller.ConsentRequestController;
import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.ConsentRequestChangeEnum;
import ch.agridata.agreement.dto.ConsentRequestOpenedDto;
import ch.agridata.agreement.dto.ConsentRequestProducerViewDto;
import ch.agridata.agreement.dto.ConsentRequestStateEnum;
import ch.agridata.agreement.dto.OpenConsentRequestsForUidsDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers;
import integration.testutils.TestDataIdentifiers.Bur;
import integration.testutils.TestDataIdentifiers.Uid;
import integration.testutils.TestUserEnum;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestTest {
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
  void givenProducer_whenGetConsentRequest_thenConsentRequestReturned() {
    AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH + "/" + SQ83_CHE102000002)
        .then().statusCode(200)
        .body("id", equalTo(SQ83_CHE102000002.toString()))
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenProducer_whenGetConsentRequestOfDifferentUser_thenShouldReturnNotFound() {
    AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH + "/" + SQ83_CHE101000001)
        .then().statusCode(404);

  }

  @Test
  void givenProducer_whenConsentRequestAreRequestedWithoutExplicitUid_thenAllConsentRequestsReturned() {
    AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH)
        .then().statusCode(200)
        .body("size()", equalTo(12))
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenProducer_whenConsentRequestAreRequestedWithExplicitUid_thenFilteredConsentRequestsReturned() {
    AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH + "?dataProducerUid=" + Uid.CHE102000001)
        .then().statusCode(200)
        .body("size()", equalTo(7))
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenProducer_whenConsentRequestAreRequestedWithUncorrelatedUid_thenNoConsentRequestsReturned() {
    AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH + "?dataProducerUid=" + Uid.CHE101000001)
        .then().statusCode(200)
        .body("size()", equalTo(0))
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenWithdrawnConsentRequest_whenProducerGetsConsentRequests_thenWithdrawnConsentRequestHidden() {
    var requestId = TestDataIdentifiers.ConsentRequest.BK68_CHE102000001.uuid();
    assertThat(getConsentRequestsAsProducerB()).extracting(ConsentRequestProducerViewDto::id).contains(requestId);

    withdrawAs(CONSUMER_BIO_SUISSE, requestId);

    assertThat(getConsentRequestsAsProducerB()).extracting(ConsentRequestProducerViewDto::id).doesNotContain(requestId);
    AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH + "/" + requestId)
        .then().statusCode(404);
  }

  @Test
  void givenProducer_whenOpenConsentRequests_thenCreatedConsentRequestReturned() throws JsonProcessingException {
    List<ConsentRequestOpenedDto> createdConsentRequests =
        putConsentRequests(TestDataIdentifiers.DataRequest.BK68.uuid(), companyUidsOfProducerB())
            .then().statusCode(200)
            .extract().as(new TypeRef<>() {
            });
    assertThat(createdConsentRequests).hasSize(2).extracting(ConsentRequestOpenedDto::dataProducerUid)
        .containsExactlyInAnyOrderElementsOf(companyUidsOfProducerB());

    // BK68 has UID based data products only, so no BUR consent request must be created
    assertThat(consentRequestRowsOfProducerB(TestDataIdentifiers.DataRequest.BK68.uuid()))
        .hasSize(2)
        .allSatisfy(row -> assertThat(row[1]).isNull());
  }

  @Test
  void givenDataRequestWithBurProducts_whenOpenConsentRequests_thenBurConsentRequestsAreCreatedAsWell() throws JsonProcessingException {
    var createdConsentRequests = createConsentRequestsForBurBasedDataRequest();

    assertThat(createdConsentRequests).hasSize(5)
        .extracting(
            ConsentRequestOpenedDto::dataProducerUid,
            ConsentRequestOpenedDto::dataProducerBur,
            ConsentRequestOpenedDto::change
        )
        .containsExactlyInAnyOrder(
            tuple(Uid.CHE102000001.name(), null, ConsentRequestChangeEnum.CREATED),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920004.getCode(), ConsentRequestChangeEnum.CREATED),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920006.getCode(), ConsentRequestChangeEnum.CREATED),
            tuple(Uid.CHE102000002.name(), null, ConsentRequestChangeEnum.CREATED),
            tuple(Uid.CHE102000002.name(), Bur.CODE_99920005.getCode(), ConsentRequestChangeEnum.CREATED)
        );

    assertThat(consentRequestRowsOfProducerB(UG75.uuid()))
        .extracting(row -> row[0], row -> row[1], row -> row[2], row -> row[3])
        .containsExactlyInAnyOrder(
            tuple(Uid.CHE102000001.name(), null, null, null),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920004.getCode(), RELATION_SINCE, null),
            tuple(Uid.CHE102000001.name(), Bur.CODE_99920006.getCode(), PARENT_RELATION_SINCE, null),
            tuple(Uid.CHE102000002.name(), null, null, null),
            tuple(Uid.CHE102000002.name(), Bur.CODE_99920005.getCode(), RELATION_SINCE, null)
        );
  }

  @Test
  void givenExistingConsentRequests_whenOpenConsentRequestsAgain_thenNothingIsDuplicated() throws JsonProcessingException {
    createConsentRequestsForBurBasedDataRequest();

    var createdConsentRequests = createConsentRequestsForBurBasedDataRequest();

    assertThat(createdConsentRequests).hasSize(5)
        .extracting(ConsentRequestOpenedDto::change)
        .containsOnly(ConsentRequestChangeEnum.EXISTING);
    assertThat(consentRequestRowsOfProducerB(UG75.uuid())).hasSize(5);
  }

  @Test
  void givenTerminatedBurRelation_whenOpenConsentRequestsAgain_thenNewActiveRowIsCreatedAndTerminatedRowStaysUntouched()
      throws JsonProcessingException {
    createConsentRequestsForBurBasedDataRequest();

    // The farm's relation to CHE102000001/99920004 ended, e.g. because ownership changed away and back again.
    var terminatedAt = LocalDateTime.of(2026, 1, 1, 0, 0);
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery("""
            UPDATE consent_request SET uid_bur_relation_until = :terminatedAt
            WHERE data_request_id = :dataRequestId AND data_producer_uid = :uid AND data_producer_bur = :bur
            """)
        .setParameter("terminatedAt", terminatedAt)
        .setParameter("dataRequestId", UG75.uuid())
        .setParameter("uid", Uid.CHE102000001.name())
        .setParameter("bur", Bur.CODE_99920004.getCode())
        .executeUpdate());

    // Creating consent requests again must not fail on the unique index and must not touch the terminated row.
    createConsentRequestsForBurBasedDataRequest();

    assertThat(consentRequestRowsOfProducerB(UG75.uuid()))
        .filteredOn(row -> Uid.CHE102000001.name().equals(row[0]) && Bur.CODE_99920004.getCode().equals(row[1]))
        .extracting(row -> row[2], row -> row[3])
        .containsExactlyInAnyOrder(
            tuple(RELATION_SINCE, terminatedAt),
            tuple(RELATION_SINCE, null)
        );
  }

  @Test
  void givenWithdrawnUidConsentRequest_whenOpenConsentRequests_thenExistingConsentRequestIsReopened() throws JsonProcessingException {
    var requestId = TestDataIdentifiers.ConsentRequest.BK68_CHE102000001.uuid();
    withdrawAs(CONSUMER_BIO_SUISSE, requestId);

    List<ConsentRequestOpenedDto> openedConsentRequests =
        putConsentRequests(TestDataIdentifiers.DataRequest.BK68.uuid(), List.of(Uid.CHE102000001.name()))
            .then().statusCode(200)
            .extract().as(new TypeRef<>() {
            });

    assertThat(openedConsentRequests).singleElement().satisfies(opened -> {
      assertThat(opened.id()).isEqualTo(requestId);
      assertThat(opened.change()).isEqualTo(ConsentRequestChangeEnum.REOPENED);
    });
    assertThat(getConsentRequestsAsProducerB())
        .filteredOn(consentRequest -> consentRequest.id().equals(requestId))
        .singleElement()
        .satisfies(consentRequest -> {
          assertThat(consentRequest.stateCode()).isEqualTo(ConsentRequestStateEnum.OPENED);
          assertThat(consentRequest.requestDate()).isEqualTo(LocalDate.of(2025, 3, 14));
        });
  }

  @Test
  void givenWithdrawnBurConsentRequest_whenOpenConsentRequestsAgain_thenExistingConsentRequestIsReopened()
      throws JsonProcessingException {
    var consentRequestsOfUid = createConsentRequestsForBurBasedDataRequest().stream()
        .filter(created -> Uid.CHE102000002.name().equals(created.dataProducerUid()))
        .toList();
    var uidConsentRequestId = consentRequestsOfUid.stream()
        .filter(created -> created.dataProducerBur() == null)
        .findFirst().orElseThrow()
        .id();
    var burConsentRequestId = consentRequestsOfUid.stream()
        .filter(created -> Bur.CODE_99920005.getCode().equals(created.dataProducerBur()))
        .findFirst().orElseThrow()
        .id();

    // 99920005 is the only BUR of CHE102000002, so withdrawing it rolls the UID consent request up to WITHDRAWN as well
    withdrawAs(CONSUMER_BLV_1, burConsentRequestId);
    assertThat(stateCodeOf(uidConsentRequestId)).isEqualTo(ConsentRequestStateEnum.WITHDRAWN.name());

    var createdConsentRequests = createConsentRequestsForBurBasedDataRequest();

    // The UID consent request is not reopened directly, but the sync derives OPENED from its reopened BUR consent request
    assertThat(createdConsentRequests).hasSize(5)
        .extracting(ConsentRequestOpenedDto::id, ConsentRequestOpenedDto::change)
        .contains(
            tuple(burConsentRequestId, ConsentRequestChangeEnum.REOPENED),
            tuple(uidConsentRequestId, ConsentRequestChangeEnum.REOPENED)
        );
    assertThat(createdConsentRequests)
        .filteredOn(opened -> opened.change() == ConsentRequestChangeEnum.REOPENED)
        .hasSize(2);
    assertThat(consentRequestRowsOfProducerB(UG75.uuid())).hasSize(5);
    assertThat(stateCodeOf(burConsentRequestId)).isEqualTo(ConsentRequestStateEnum.OPENED.name());
    assertThat(stateCodeOf(uidConsentRequestId)).isEqualTo(ConsentRequestStateEnum.OPENED.name());
  }

  @Test
  void givenUnauthorizedUid_whenOpenConsentRequests_thenNoConsentRequestIsCreated() throws JsonProcessingException {
    putConsentRequests(UG75.uuid(), List.of(Uid.CHE102000001.name(), Uid.CHE101000001.name()))
        .then().statusCode(400);

    // The whole call fails, the authorized UID must not be persisted either
    assertThat(consentRequestRowsOfProducerB(UG75.uuid())).isEmpty();
  }

  @Test
  void givenUnknownDataRequest_whenOpenConsentRequests_thenNotFound() throws JsonProcessingException {
    putConsentRequests(UUID.randomUUID(), List.of(Uid.CHE102000001.name()))
        .then().statusCode(404);
  }

  @Test
  void givenNoUids_whenOpenConsentRequests_thenBadRequest() throws JsonProcessingException {
    putConsentRequests(UG75.uuid(), List.of())
        .then().statusCode(400);
  }

  private List<ConsentRequestProducerViewDto> getConsentRequestsAsProducerB() {
    return AuthTestUtils.requestAs(PRODUCER_B)
        .when().get(ConsentRequestController.PATH)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });
  }

  private void withdrawAs(TestUserEnum consumer, UUID consentRequestId) {
    AuthTestUtils.requestAs(consumer)
        .contentType(JSON)
        .body(String.format("\"%s\"", ConsentRequestStateEnum.WITHDRAWN))
        .when().put(ConsentRequestController.PATH + "/" + consentRequestId + "/status")
        .then().statusCode(204);
  }

  private List<ConsentRequestOpenedDto> createConsentRequestsForBurBasedDataRequest() throws JsonProcessingException {
    return putConsentRequests(UG75.uuid(), companyUidsOfProducerB())
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });
  }

  private Response putConsentRequests(UUID dataRequestId, List<String> uids) throws JsonProcessingException {
    return AuthTestUtils.requestAs(PRODUCER_B)
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(OpenConsentRequestsForUidsDto.builder().uids(uids).build()))
        .when().put(DataRequestController.PATH_V1 + "/" + dataRequestId + "/consent-requests/open");
  }

  private List<String> companyUidsOfProducerB() {
    return PRODUCER_B.getCompanyUids().stream().map(Uid::name).toList();
  }

  @SuppressWarnings("unchecked")
  private List<String> auditActionsOf(UUID entityId) {
    return entityManager.createNativeQuery("SELECT action_code FROM audit_log WHERE entity_id = :entityId ORDER BY timestamp")
        .setParameter("entityId", entityId)
        .getResultList();
  }

  private Object stateCodeOf(UUID consentRequestId) {
    return entityManager.createNativeQuery("SELECT state_code FROM consent_request WHERE id = :id")
        .setParameter("id", consentRequestId)
        .getSingleResult();
  }

  @SuppressWarnings("unchecked")
  private List<Object[]> consentRequestRowsOfProducerB(UUID dataRequestId) {
    return entityManager.createNativeQuery("""
            SELECT data_producer_uid, data_producer_bur, uid_bur_relation_since, uid_bur_relation_until
            FROM consent_request
            WHERE data_request_id = :dataRequestId AND archived = false AND data_producer_uid IN :dataProducerUids
            """)
        .setParameter("dataRequestId", dataRequestId)
        .setParameter("dataProducerUids", PRODUCER_B.getCompanyUids().stream().map(Uid::name).toList())
        .getResultList();
  }
}
