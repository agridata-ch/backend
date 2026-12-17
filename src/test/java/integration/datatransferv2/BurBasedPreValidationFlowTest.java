package integration.datatransferv2;

import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;

import ch.agridata.datatransferv2.controller.DataTransferController;
import ch.agridata.product.persistence.DataProductEntity;
import com.github.tomakehurst.wiremock.client.WireMock;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.Bur;
import integration.testutils.TestDataIdentifiers.DataProduct;
import integration.testutils.TestDataIdentifiers.Identifier;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.test.junit.QuarkusTest;
import java.util.Map;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@QuarkusTest
@RequiredArgsConstructor
@ConnectWireMock
class BurBasedPreValidationFlowTest {

  // Acontrol product without date placeholder in its template
  private static final Identifier<DataProductEntity> PRODUCT_WITHOUT_DATE_PLACEHOLDERS = DataProduct.UUID_54019A06;

  WireMock wireMock;

  static Stream<Map<String, String>> dateParameters() {
    return Stream.of(
        Map.of(),
        Map.of("date", "2020-01-01"),
        Map.of("dateFrom", "2020-01-01", "dateTo", "2020-12-31"),
        Map.of("dateTimeFrom", "2020-01-01T00:00:00", "dateTimeTo", "2020-12-31T00:00:00"));
  }

  @ParameterizedTest
  @MethodSource("dateParameters")
  void givenGrantedConsentOfEndedUidBurRelation_whenProductRequested_thenForbiddenReturned(Map<String, String> dateParams) {
    // The only consent of A99910006 in EN31 is GRANTED, but its UID/BUR relation ended 30 days ago. Date parameters
    // within the ended relation must not authorize the request, as the provider returns current data regardless of them.
    var request = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .pathParam("productId", PRODUCT_WITHOUT_DATE_PLACEHOLDERS.uuid())
        .queryParam("bur", Bur.CODE_99910006.getCode())
        .queryParam("pageSize", "5")
        .queryParam("pageOffset", "0");
    dateParams.forEach(request::queryParam);

    request.when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(403);

    wireMock.verifyThat(0, WireMock.postRequestedFor(WireMock.urlPathMatching("/acontrol/.*"))
        .withRequestBody(WireMock.containing(Bur.CODE_99910006.getCode())));
  }
}
