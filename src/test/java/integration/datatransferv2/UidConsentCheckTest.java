package integration.datatransferv2;

import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;

import ch.agridata.datatransferv2.controller.DataTransferController;
import ch.agridata.product.persistence.DataProductEntity;
import com.github.tomakehurst.wiremock.client.WireMock;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.ConsentRequest;
import integration.testutils.TestDataIdentifiers.DataProduct;
import integration.testutils.TestDataIdentifiers.DataRequest;
import integration.testutils.TestDataIdentifiers.Identifier;
import integration.testutils.TestDataIdentifiers.Uid;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.response.ValidatableResponse;
import jakarta.persistence.EntityManager;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Verifies that the UID-based consent check is decided by the UID consent request alone, never by BUR consent requests of the same UID.
 */
@QuarkusTest
@RequiredArgsConstructor
@ConnectWireMock
class UidConsentCheckTest {

  private static final Identifier<DataProductEntity> PRODUCT_UID_BASED_PRE_VALIDATION = DataProduct.UUID_085E4B72;
  private static final Uid PRODUCER_UID = Uid.CHE103000001;
  private static final String PRODUCER_BUR = "A99930001";

  private final Flyway flyway;
  private final EntityManager entityManager;

  WireMock wireMock;

  @BeforeEach
  void setUp() {
    flyway.migrate();
    wireMock.resetToDefaultMappings();
  }

  @ParameterizedTest
  @CsvSource({
      "DECLINED, false",
      "DECLINED, true",
      "OPENED, false",
      "OPENED, true",
      "WITHDRAWN, false",
      "WITHDRAWN, true"
  })
  void givenUidConsentNotGrantedAndBurConsentGranted_whenProductRequested_thenForbidden(String uidState, boolean burRelationEnded) {
    setUidConsentRequestState(uidState);
    insertGrantedBurConsentRequest(burRelationEnded);

    fetchProduct().statusCode(403);

    wireMock.verifyThat(0, WireMock.anyRequestedFor(WireMock.urlPathMatching(".*/agis/structure-data/.*")));
  }

  @Test
  void givenUidConsentGrantedAndEndedBurConsentGranted_whenProductRequested_thenProductReturned() {
    insertGrantedBurConsentRequest(true);

    fetchProduct().statusCode(200);
  }

  private ValidatableResponse fetchProduct() {
    return AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .pathParam("productId", PRODUCT_UID_BASED_PRE_VALIDATION.uuid())
        .queryParam("uid", PRODUCER_UID.name())
        .queryParam("year", 2024)
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then();
  }

  private void setUidConsentRequestState(String state) {
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery(
            "UPDATE consent_request SET state_code = :state WHERE id = :id")
        .setParameter("state", state)
        .setParameter("id", ConsentRequest.JP09_CHE103000001.uuid())
        .executeUpdate());
  }

  /**
   * Inserts a BUR consent request into JP09 with native SQL, as the test data of JP09 contains UID consent requests only.
   */
  private void insertGrantedBurConsentRequest(boolean burRelationEnded) {
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery("""
            INSERT INTO consent_request
              (id, archived, created_at, modified_at, data_producer_uid, data_producer_bur, state_code, data_request_id,
               request_date, last_state_change_date, uid_bur_relation_since, uid_bur_relation_until)
            VALUES
              (:id, false, NOW(), NOW(), :uid, :bur, 'GRANTED', :dataRequestId,
               NOW(), NOW(), '2000-01-01 00:00:00'::timestamp, CASE WHEN :ended THEN NOW() END)
            """)
        .setParameter("id", UUID.randomUUID())
        .setParameter("uid", PRODUCER_UID.name())
        .setParameter("bur", PRODUCER_BUR)
        .setParameter("dataRequestId", DataRequest.JP09.uuid())
        .setParameter("ended", burRelationEnded)
        .executeUpdate());
  }
}
