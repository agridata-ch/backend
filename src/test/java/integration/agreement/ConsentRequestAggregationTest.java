package integration.agreement;

import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.CONSUMER_BLV_1;
import static integration.testutils.TestUserEnum.PRODUCER_A;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE;

import ch.agridata.agreement.controller.ConsentRequestAggregationController;
import ch.agridata.agreement.controller.ConsentRequestController;
import ch.agridata.agreement.dto.ConsentRequestAggregationDto;
import ch.agridata.agreement.dto.ConsentRequestAggregationStateEnum;
import ch.agridata.agreement.dto.ConsentRequestAggregationSummaryDto;
import ch.agridata.agreement.dto.ConsentRequestProducerViewV2Dto;
import ch.agridata.agreement.dto.ConsentRequestStateEnum;
import ch.agridata.agreement.persistence.DataRequestEntity;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers;
import integration.testutils.TestUserEnum;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestAggregationTest {
  private final EntityManager entityManager;
  private final Flyway flyway;

  @BeforeEach
  void setUp() {
    flyway.migrate();
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationsWithoutUid_thenReturn400() {
    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH)
        .then().statusCode(400)
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationsWithUnauthorizedUid_thenReturn200AndEmptyList() {
    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE102000001)
        .then().statusCode(200)
        .body("size()", equalTo(0))
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationsWithAuthorizedUid_thenReturn200AndAggregations() {
    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .body("size()", equalTo(9))
        .extract().as(new TypeRef<>() {
        });
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregations_thenSummaryHasAggregatedFieldsAndOrderedConsentRequests() {
    List<ConsentRequestAggregationSummaryDto> aggregations = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var en31 = aggregations.stream()
        .filter(aggregation -> aggregation.id().equals(TestDataIdentifiers.DataRequest.EN31.uuid()))
        .findFirst()
        .orElseThrow();

    assertThat(en31.stateCode()).isEqualTo(ConsentRequestAggregationStateEnum.PARTIALLY_OPENED);
    assertThat(en31.requestDate()).isEqualTo(LocalDate.of(2026, 6, 5));
    assertThat(en31.showStateAsMigratedFromMaf()).isFalse();
    assertThat(en31.showStateAsMigratedFromTvd()).isFalse();

    // ordered by id
    assertThat(en31.consentRequests())
        .extracting(ConsentRequestAggregationSummaryDto.ConsentRequestStateDto::id)
        .containsExactly(
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910004.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910003.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910002.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001.uuid()
        );
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationsWithMafMigration_thenOnlyMafMigrationFlagIsSet() {
    List<ConsentRequestAggregationSummaryDto> aggregations = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var jp09 = aggregations.stream()
        .filter(aggregation -> aggregation.id().equals(TestDataIdentifiers.DataRequest.JP09.uuid()))
        .findFirst()
        .orElseThrow();

    assertThat(jp09.showStateAsMigratedFromMaf()).isTrue();
    assertThat(jp09.showStateAsMigratedFromTvd()).isFalse();
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationWithMafMigration_thenOnlyMafMigrationFlagIsSet() {
    ConsentRequestAggregationDto jp09 = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.JP09.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001
        )
        .then().statusCode(200)
        .extract().as(ConsentRequestAggregationDto.class);

    assertThat(jp09.showStateAsMigratedFromMaf()).isTrue();
    assertThat(jp09.showStateAsMigratedFromTvd()).isFalse();
    assertThat(jp09.consentRequests())
        .isNotEmpty()
        .extracting(ConsentRequestProducerViewV2Dto::showStateAsMigratedFromMaf)
        .containsOnly(true);
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationWithUnknownDataProducerUid_thenReturn404() {
    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.BK68.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE102000001
        )
        .then().statusCode(404);
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregation_thenReturn200AndFullDetailsWithDataProducerBurSetForBurAndNullForUid() {
    ConsentRequestAggregationDto en31 = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.EN31.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001
        )
        .then().statusCode(200)
        .extract().as(ConsentRequestAggregationDto.class);

    var uidConsentRequest = findConsentRequest(
        en31.consentRequests(),
        TestDataIdentifiers.ConsentRequest.EN31_CHE101000001.uuid()
    );
    var burConsentRequest = findConsentRequest(
        en31.consentRequests(),
        TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910003.uuid()
    );

    assertThat(uidConsentRequest.dataProducerBur()).isNull();
    assertThat(burConsentRequest.dataProducerBur()).isEqualTo(TestDataIdentifiers.Bur.CODE_99910003.getCode());

    assertThat(en31.consentRequests())
        .extracting(ConsentRequestProducerViewV2Dto::id)
        .containsExactlyInAnyOrder(
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910002.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910003.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910004.uuid()
        );
    assertThat(en31.consentRequests())
        .extracting(ConsentRequestProducerViewV2Dto::stateCode)
        .containsExactlyInAnyOrder(
            ConsentRequestStateEnum.GRANTED,
            ConsentRequestStateEnum.GRANTED,
            ConsentRequestStateEnum.OPENED,
            ConsentRequestStateEnum.DECLINED
        );

    assertThat(en31.stateCode()).isEqualTo(ConsentRequestAggregationStateEnum.PARTIALLY_OPENED);
    assertThat(en31.requestDate()).isEqualTo(LocalDate.of(2026, 6, 5));
    assertThat(en31.showStateAsMigratedFromMaf()).isFalse();
    assertThat(en31.showStateAsMigratedFromTvd()).isFalse();
    assertThat(en31.lastStateChangeDate()).isEqualTo(LocalDateTime.of(2026, 6, 8, 14, 30));
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationsWithTvdMigration_thenOnlyTvdMigrationFlagIsSet() {
    List<ConsentRequestAggregationSummaryDto> aggregations = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var blv01 = aggregations.stream()
        .filter(aggregation -> aggregation.id().equals(TestDataIdentifiers.DataRequest.UG75.uuid()))
        .findFirst()
        .orElseThrow();

    assertThat(blv01.showStateAsMigratedFromTvd()).isTrue();
    assertThat(blv01.showStateAsMigratedFromMaf()).isFalse();
    assertThat(blv01.showStateAsMigrated()).isFalse();
  }

  @Test
  void givenProducer_whenGetConsentRequestAggregationWithTvdMigration_thenOnlyTvdMigrationFlagIsSet() {
    ConsentRequestAggregationDto blv01 = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.UG75.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001
        )
        .then().statusCode(200)
        .extract().as(ConsentRequestAggregationDto.class);

    assertThat(blv01.showStateAsMigratedFromTvd()).isTrue();
    assertThat(blv01.showStateAsMigratedFromMaf()).isFalse();
    assertThat(blv01.showStateAsMigrated()).isFalse();
    assertThat(blv01.consentRequests())
        .isNotEmpty()
        .extracting(ConsentRequestProducerViewV2Dto::showStateAsMigratedFromTvd)
        .containsOnly(true);
  }

  @Test
  void givenProducerWithOnlyLegallyPermittedConsentRequests_whenGetConsentRequestAggregations_thenAggregatedStateIsLegallyPermitted() {
    var dataRequestId = insertDataRequestWithLegallyPermittedConsentRequests();

    List<ConsentRequestAggregationSummaryDto> aggregations = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var aggregation = aggregations.stream()
        .filter(candidate -> candidate.id().equals(dataRequestId))
        .findFirst()
        .orElseThrow();

    assertThat(aggregation.stateCode()).isEqualTo(ConsentRequestAggregationStateEnum.LEGALLY_PERMITTED);
    assertThat(aggregation.consentRequests()).hasSize(2);
  }

  @Test
  void givenWithdrawnConsentRequests_whenGetConsentRequestAggregations_thenAggregationHidden() {
    // A99910003 is already withdrawn, withdrawing A99910002 withdraws the UID consent request as well
    withdrawAs(CONSUMER_BLV_1, TestDataIdentifiers.ConsentRequest.UG75_CHE101000001_A99910002.uuid());

    List<ConsentRequestAggregationSummaryDto> aggregations = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(aggregations)
        .hasSize(8)
        .extracting(ConsentRequestAggregationSummaryDto::id)
        .doesNotContain(TestDataIdentifiers.DataRequest.UG75.uuid());
  }

  @Test
  void givenWithdrawnConsentRequests_whenGetConsentRequestAggregation_thenReturn404() {
    withdrawAs(CONSUMER_BLV_1, TestDataIdentifiers.ConsentRequest.UG75_CHE101000001_A99910002.uuid());

    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.UG75.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001
        )
        .then().statusCode(404);
  }

  @ParameterizedTest
  @EnumSource(value = DataRequestEntity.DataRequestStateEnum.class, names = {"ACTIVE", "PAUSED", "TERMINATION_PENDING"})
  void givenDataRequestInVisibleState_whenGetConsentRequestAggregations_thenAggregationShown(DataRequestEntity.DataRequestStateEnum state) {
    setDataRequestState(TestDataIdentifiers.DataRequest.EN31.uuid(), state);

    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .body("id", hasItem(TestDataIdentifiers.DataRequest.EN31.uuid().toString()));
  }

  @ParameterizedTest
  @EnumSource(value = DataRequestEntity.DataRequestStateEnum.class, names = {"ACTIVE", "PAUSED", "TERMINATION_PENDING"}, mode = EXCLUDE)
  void givenDataRequestInHiddenState_whenGetConsentRequestAggregations_thenAggregationHidden(DataRequestEntity.DataRequestStateEnum state) {
    setDataRequestState(TestDataIdentifiers.DataRequest.EN31.uuid(), state);

    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .body("id", not(hasItem(TestDataIdentifiers.DataRequest.EN31.uuid().toString())));

    AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.EN31.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001
        )
        .then().statusCode(404);
  }

  @Test
  void givenPartiallyWithdrawnConsentRequests_whenGetConsentRequestAggregations_thenOnlyRemainingConsentRequestsShown() {
    withdrawAs(CONSUMER_BIO_SUISSE, TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910004.uuid());

    List<ConsentRequestAggregationSummaryDto> aggregations = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(ConsentRequestAggregationController.PATH + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001)
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var en31 = aggregations.stream()
        .filter(aggregation -> aggregation.id().equals(TestDataIdentifiers.DataRequest.EN31.uuid()))
        .findFirst()
        .orElseThrow();

    assertThat(en31.stateCode()).isEqualTo(ConsentRequestAggregationStateEnum.PARTIALLY_OPENED);
    assertThat(en31.consentRequests())
        .extracting(ConsentRequestAggregationSummaryDto.ConsentRequestStateDto::id)
        .containsExactlyInAnyOrder(
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910002.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910003.uuid()
        );
  }

  @Test
  void givenPartiallyWithdrawnConsentRequests_whenGetConsentRequestAggregation_thenOnlyRemainingConsentRequestsShown() {
    withdrawAs(CONSUMER_BIO_SUISSE, TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910004.uuid());

    ConsentRequestAggregationDto en31 = AuthTestUtils.requestAs(PRODUCER_A)
        .when().get(
            ConsentRequestAggregationController.PATH + "/" + TestDataIdentifiers.DataRequest.EN31.uuid()
                + "?dataProducerUid=" + TestDataIdentifiers.Uid.CHE101000001
        )
        .then().statusCode(200)
        .extract().as(ConsentRequestAggregationDto.class);

    assertThat(en31.stateCode()).isEqualTo(ConsentRequestAggregationStateEnum.PARTIALLY_OPENED);
    assertThat(en31.consentRequests())
        .extracting(ConsentRequestProducerViewV2Dto::id)
        .containsExactlyInAnyOrder(
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910002.uuid(),
            TestDataIdentifiers.ConsentRequest.EN31_CHE101000001_A99910003.uuid()
        );
  }

  private static void withdrawAs(TestUserEnum consumer, UUID consentRequestId) {
    AuthTestUtils.requestAs(consumer).contentType(ContentType.JSON)
        .body(String.format("\"%s\"", ConsentRequestStateEnum.WITHDRAWN)).when()
        .put(ConsentRequestController.PATH + "/" + consentRequestId + "/status")
        .then().statusCode(204);
  }

  /**
   * Inserts, in its own committed transaction, a legally permitted data request from the federal authority
   * {@code CHE403244345} (BLV) together with two {@code LEGALLY_PERMITTED} consent requests for {@code CHE101000001}, so the
   * running endpoint sees them. Uses native SQL to bypass the auditing listener, which requires an authenticated user. Returns
   * the data request id.
   */
  private UUID insertDataRequestWithLegallyPermittedConsentRequests() {
    var dataRequestId = UUID.randomUUID();
    QuarkusTransaction.requiringNew().run(() -> {
      entityManager.createNativeQuery("""
              INSERT INTO data_request
                (id, human_friendly_id, archived, created_at, modified_at, data_consumer_uid, title, description, purpose,
                 state_code, submission_date, data_consumer_city, data_consumer_country, data_consumer_legal_name,
                 data_consumer_display_name, data_consumer_street, data_consumer_zip, contact_phone_number,
                 contact_email_address, target_group, consumer_signature_type, provider_signature_type, advantages)
              VALUES
                (:id, 'LP01', false, NOW(), NOW(), 'CHE403244345',
                 jsonb_build_object('de', 'Tiergesundheitsdaten zur Tierseuchenüberwachung',
                                    'fr', 'Données de santé animale pour la surveillance des épizooties',
                                    'it', 'Dati sulla salute degli animali per la sorveglianza delle epizoozie'),
                 jsonb_build_object('de', 'Übermittlung von Betriebs- und Tierdaten an das BLV zur Erfüllung der gesetzlichen Aufgaben der Tierseuchenüberwachung gemäss Tierseuchengesetz.',
                                    'fr', 'Transmission des données d''exploitation et animales à l''OSAV pour l''accomplissement des tâches légales de surveillance des épizooties selon la loi sur les épizooties.',
                                    'it', 'Trasmissione dei dati aziendali e animali all''USAV per l''adempimento dei compiti legali di sorveglianza delle epizoozie secondo la legge sulle epizoozie.'),
                 jsonb_build_object('de', 'Gesetzlich vorgeschriebene Überwachung der Tiergesundheit und Prävention von Tierseuchen.',
                                    'fr', 'Surveillance légalement prescrite de la santé animale et prévention des épizooties.',
                                    'it', 'Sorveglianza legalmente prescritta della salute degli animali e prevenzione delle epizoozie.'),
                 'ACTIVE', '2025-03-11 09:27:55'::timestamp, 'Bern', 'CH',
                 'Bundesamt für Lebensmittelsicherheit und Veterinärwesen BLV',
                 jsonb_build_object('de', 'BLV', 'fr', 'OSAV', 'it', 'USAV'), 'Musterweg 2', '3001',
                 '+41 12 345 67 89', 'info@blv.admin.ch', 'Alle Tierhalter',
                 'COLLECTIVE_SIGNATURE', 'COLLECTIVE_SIGNATURE', '[]'::jsonb)
              """)
          .setParameter("id", dataRequestId)
          .executeUpdate();

      entityManager.createNativeQuery("""
              INSERT INTO consent_request
                (id, archived, created_at, modified_at, data_producer_uid, data_producer_bur, state_code, data_request_id)
              VALUES
                (:uidBasedId, false, NOW(), NOW(), :uid, NULL, 'LEGALLY_PERMITTED', :dataRequestId),
                (:burBasedId, false, NOW(), NOW(), :uid, 'A99910099', 'LEGALLY_PERMITTED', :dataRequestId)
              """)
          .setParameter("uidBasedId", UUID.randomUUID())
          .setParameter("burBasedId", UUID.randomUUID())
          .setParameter("uid", TestDataIdentifiers.Uid.CHE101000001.name())
          .setParameter("dataRequestId", dataRequestId)
          .executeUpdate();
    });
    return dataRequestId;
  }

  private void setDataRequestState(UUID dataRequestId, DataRequestEntity.DataRequestStateEnum state) {
    QuarkusTransaction.requiringNew().run(() -> entityManager
        .createNativeQuery("UPDATE data_request SET state_code = :state WHERE id = :id")
        .setParameter("state", state.name())
        .setParameter("id", dataRequestId)
        .executeUpdate());
  }

  private static ConsentRequestProducerViewV2Dto findConsentRequest(List<ConsentRequestProducerViewV2Dto> consentRequests, UUID id) {
    return consentRequests.stream()
        .filter(consentRequest -> consentRequest.id().equals(id))
        .findFirst()
        .orElseThrow();
  }
}
