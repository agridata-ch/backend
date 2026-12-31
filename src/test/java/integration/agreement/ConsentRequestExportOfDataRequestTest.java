package integration.agreement;

import static integration.testutils.TestUserEnum.ADMIN;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.DataRequestDto;
import ch.agridata.agreement.dto.DataRequestStateEnum;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers;
import io.quarkus.test.junit.QuarkusTest;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestExportOfDataRequestTest {

  private final Flyway flyway;
  private final Clock clock;

  @BeforeEach
  void setUp() {
    flyway.migrate();
  }

  @Test
  void givenDataRequestOfCurrentConsumer_whenExporting_thenCsvContainsActiveConsentRequestsSortedByUidAndBur() {
    // EN31 also has a BUR-based consent request (A99910006) with a terminated UID/BUR relation, which must be excluded.
    var response = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(exportPath(TestDataIdentifiers.DataRequest.EN31))
        .then().statusCode(200)
        .contentType("text/csv")
        .header("Content-Disposition", "attachment; filename=\"consent-requests-EN31-" + LocalDate.now(clock) + ".csv\"")
        .extract().asByteArray();

    assertThat(new String(response, StandardCharsets.UTF_8)).isEqualTo("\uFEFF" + """
        uid;bur;requestDate;lastChangeDate;stateCode\r
        "CHE101000001";;2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE101000001";"A99910002";2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE101000001";"A99910003";2026-06-05 14:30:00;;OPENED\r
        "CHE101000001";"A99910004";2026-06-05 14:30:00;2026-06-08 14:30:00;DECLINED\r
        "CHE102000001";;2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE102000001";"A99920004";2026-06-05 14:30:00;;OPENED\r
        "CHE102000001";"A99920006";2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE103000001";;2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE103000001";"A99930004";2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE103000002";;2026-06-05 14:30:00;;OPENED\r
        "CHE103000002";"A99930005";2026-06-05 14:30:00;;OPENED\r
        "CHE104000002";;2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE104000002";"A99940003";2026-06-05 14:30:00;2026-06-08 14:30:00;GRANTED\r
        "CHE104000002";"A99940004";2026-06-05 14:30:00;;OPENED\r
        """);
  }

  @Test
  void givenDataRequestOfDifferentConsumer_whenExporting_thenNotFound() {
    // SQ83 does not belong to the CONSUMER_BIO_SUISSE test user.
    AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(exportPath(TestDataIdentifiers.DataRequest.SQ83))
        .then().statusCode(404);
  }

  @Test
  void givenAdmin_whenExportingNonDraftDataRequest_thenCsvIsReturned() {
    var response = AuthTestUtils.requestAs(ADMIN)
        .when().get(exportPath(TestDataIdentifiers.DataRequest.JP09))
        .then().statusCode(200)
        .contentType("text/csv")
        .extract().asByteArray();

    assertThat(new String(response, StandardCharsets.UTF_8)).isEqualTo("\uFEFF" + """
        uid;bur;requestDate;lastChangeDate;stateCode\r
        "CHE101000001";;2025-06-03 00:00:00;2025-07-03 00:00:00;GRANTED\r
        "CHE102000002";;2025-10-15 08:30:00;;OPENED\r
        "CHE103000001";;2025-06-03 00:00:00;2025-07-03 00:00:00;GRANTED\r
        "CHE103000002";;2025-06-03 00:00:00;2025-11-03 16:45:00;DECLINED\r
        """);
  }

  @Test
  void givenAdmin_whenExportingDraftDataRequest_thenNotFound() {
    var draftId = DataRequestTestFactory.createDataRequest().as(DataRequestDto.class).id();

    AuthTestUtils.requestAs(ADMIN)
        .when().get(exportPath(draftId))
        .then().statusCode(404);
  }

  @Test
  void givenAdmin_whenExportingPausedDataRequest_thenCsvIsReturned() {
    DataRequestTestFactory.setStatusAs(TestDataIdentifiers.DataRequest.SQ83.toString(), DataRequestStateEnum.PAUSED, ADMIN)
        .then().statusCode(200);

    AuthTestUtils.requestAs(ADMIN)
        .when().get(exportPath(TestDataIdentifiers.DataRequest.SQ83))
        .then().statusCode(200)
        .contentType("text/csv");
  }

  @Test
  void givenDraftDataRequestOfCurrentConsumer_whenExporting_thenBadRequest() {
    var draftId = DataRequestTestFactory.createDataRequestAs(CONSUMER_BIO_SUISSE).as(DataRequestDto.class).id();

    AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(exportPath(draftId))
        .then().statusCode(400);
  }

  @Test
  void givenPausedDataRequestOfCurrentConsumer_whenExporting_thenCsvIsReturned() {
    DataRequestTestFactory.setStatusAs(TestDataIdentifiers.DataRequest.BK68.toString(), DataRequestStateEnum.PAUSED, ADMIN)
        .then().statusCode(200);

    AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(exportPath(TestDataIdentifiers.DataRequest.BK68))
        .then().statusCode(200)
        .contentType("text/csv");
  }

  private static String exportPath(TestDataIdentifiers.Identifier<?> dataRequestId) {
    return exportPath(dataRequestId.uuid());
  }

  private static String exportPath(UUID dataRequestId) {
    return DataRequestController.PATH_V1 + "/" + dataRequestId + "/consent-requests/export";
  }
}
