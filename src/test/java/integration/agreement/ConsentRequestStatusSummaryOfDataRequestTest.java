package integration.agreement;

import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.ConsentRequestStatusSummaryDto;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestStatusSummaryOfDataRequestTest {

  private final EntityManager entityManager;

  @Test
  void givenDataRequestWithUidAndBurBasedConsentRequests_whenRequestingStatusSummary_thenCountsAreSplitByMode() {
    // EN31 has 5 uid-based consent requests (4 GRANTED, 1 OPENED) and 9 current bur-based ones
    // (4 GRANTED, 4 OPENED, 1 DECLINED). The bur-based one with a terminated UID/BUR relation is not counted.
    ConsentRequestStatusSummaryDto summary = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.EN31 + "/consent-requests/status-summary")
        .then().statusCode(200)
        .extract().as(ConsentRequestStatusSummaryDto.class);

    assertThat(summary.uid()).isEqualTo(new ConsentRequestStatusSummaryDto.StateCountsDto(5, 1, 4, 0, 0));
    assertThat(summary.bur()).isEqualTo(new ConsentRequestStatusSummaryDto.StateCountsDto(9, 4, 4, 1, 0));
  }

  @Test
  void givenDataRequestWithOnlyUidBasedConsentRequests_whenRequestingStatusSummary_thenBurIsNull() {
    // BK68 has only uid-based consent requests: 2 GRANTED, 1 OPENED, 1 DECLINED, 2 WITHDRAWN.
    ConsentRequestStatusSummaryDto summary = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.BK68 + "/consent-requests/status-summary")
        .then().statusCode(200)
        .extract().as(ConsentRequestStatusSummaryDto.class);

    assertThat(summary.uid()).isEqualTo(new ConsentRequestStatusSummaryDto.StateCountsDto(6, 1, 2, 1, 2));
    assertThat(summary.bur()).isNull();
  }

  @Test
  void givenConsumer_whenRequestingStatusSummaryOfDataRequestOfDifferentConsumer_thenNotFound() {
    // SQ83 does not belong to the CONSUMER_BIO_SUISSE test user.
    AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests/status-summary")
        .then().statusCode(404);
  }

  @Test
  void givenConsentRequestStateChanges_whenRequestingStatusSummaryAgain_thenCountsReflectTheChange() {
    setConsentRequestState(TestDataIdentifiers.ConsentRequest.BK68_CHE104000002, "GRANTED");

    ConsentRequestStatusSummaryDto summary = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.BK68 + "/consent-requests/status-summary")
        .then().statusCode(200)
        .extract().as(ConsentRequestStatusSummaryDto.class);

    assertThat(summary.uid().open()).isZero();
    assertThat(summary.uid().granted()).isEqualTo(3);
  }

  private void setConsentRequestState(TestDataIdentifiers.Identifier<?> consentRequestId, String stateCode) {
    QuarkusTransaction.requiringNew().run(() ->
        entityManager.createNativeQuery("UPDATE consent_request SET state_code = :stateCode WHERE id = :id")
            .setParameter("stateCode", stateCode)
            .setParameter("id", consentRequestId.uuid())
            .executeUpdate());
  }
}
