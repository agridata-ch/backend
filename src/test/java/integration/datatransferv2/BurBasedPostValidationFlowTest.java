package integration.datatransferv2;

import static integration.testutils.TestUserEnum.CONSUMER_BLV_1;
import static integration.testutils.TestUserEnum.CONSUMER_BLV_WITHOUT_UID;
import static org.hamcrest.Matchers.notNullValue;

import ch.agridata.datatransferv2.controller.DataTransferController;
import ch.agridata.product.persistence.DataProductEntity;
import com.github.tomakehurst.wiremock.client.WireMock;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.Bur;
import integration.testutils.TestDataIdentifiers.DataProduct;
import integration.testutils.TestDataIdentifiers.Identifier;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.test.junit.QuarkusTest;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
@ConnectWireMock
class BurBasedPostValidationFlowTest {

  private static final Identifier<DataProductEntity> PRODUCT_BUR_BASED_POST_VALIDATION = DataProduct.UUID_E08AF9D2;
  private static final Identifier<DataProductEntity> PRODUCT_WITH_DATE_PLACEHOLDERS = DataProduct.UUID_C4D3B0A3;

  WireMock wireMock;

  @Test
  void givenAcceptedConsentRequest_whenProductRequested_thenProductReturned() {
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", Bur.CODE_99910002.getCode())
        .queryParam("recipientUid", "CHE123456789")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then().statusCode(200)
        .header("AGRIDATA-REQUEST-ID", notNullValue());

    wireMock.verifyThat(1, WireMock.getRequestedFor(
        WireMock.urlEqualTo(
            "/tvd/animal-tracing/v1.0/customer/shared-data/localunits/" + Bur.CODE_99910002.getCode()
                + "?dataPackage=TVD_FarmDataV1&recipientUid=CHE123456789")));
  }

  @Test
  void givenNoExistingConsentRequest_whenProductRequested_thenForbiddenReturned() {
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", Bur.CODE_99910004.getCode())
        .queryParam("recipientUid", "CHE123456789")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(403);

    wireMock.verifyThat(0, WireMock.anyRequestedFor(
        WireMock.urlPathMatching(".*/tvd/.*shared-data.*")));
  }

  @Test
  void givenParametersCollidingWithTemplate_whenProductRequested_thenParametersIgnored() {
    // The template has no date placeholder and fixes dataPackage: the date must not shift the consent check to the
    // historic period (which would yield 403), and neither parameter may reach the provider
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", Bur.CODE_99910002.getCode())
        .queryParam("recipientUid", "CHE123456789")
        .queryParam("date", "1999-01-01")
        .queryParam("dataPackage", "TVD_OtherV1")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(200);

    wireMock.verifyThat(1, WireMock.getRequestedFor(
        WireMock.urlEqualTo(
            "/tvd/animal-tracing/v1.0/customer/shared-data/localunits/" + Bur.CODE_99910002.getCode()
                + "?dataPackage=TVD_FarmDataV1&recipientUid=CHE123456789")));
  }

  @Test
  void givenGrantedButOutdatedConsentRequest_whenProductWithHistoricDateFromRequested_thenForbiddenReturned() {
    // The consent of A99910002 in UG75 is granted, but only covers dates from its UID/BUR relation start on 2000-01-01
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_WITH_DATE_PLACEHOLDERS.uuid())
        .queryParam("bur", Bur.CODE_99910002.getCode())
        .queryParam("recipientUid", "CHE123456789")
        .queryParam("dateFrom", "1999-01-01")
        .queryParam("dateTo", "1999-12-31")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(403);

    wireMock.verifyThat(0, WireMock.anyRequestedFor(
        WireMock.urlPathMatching(".*/tvd/.*shared-data.*")));
  }

  @Test
  void givenNoBurParameter_whenProductRequested_thenBadRequest() {
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("recipientUid", "CHE123456789")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(400);

    wireMock.verifyThat(0, WireMock.anyRequestedFor(
        WireMock.urlPathMatching(".*/tvd/.*shared-data.*")));
  }

  @Test
  void givenEmptyBurParameter_whenProductRequested_thenBadRequest() {
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", "")
        .queryParam("recipientUid", "CHE123456789")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(400);

    wireMock.verifyThat(0, WireMock.anyRequestedFor(
        WireMock.urlPathMatching(".*/tvd/.*shared-data.*")));
  }

  @Test
  void givenInvalidBurParameter_whenProductRequested_thenBadRequest() {
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", "=1+1;A99910002")
        .queryParam("recipientUid", "CHE123456789")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(400);

    wireMock.verifyThat(0, WireMock.anyRequestedFor(
        WireMock.urlPathMatching(".*/tvd/.*shared-data.*")));
  }

  @Test
  void givenNoConsumerUidInTokenButInResponseHeader_whenProductRequested_thenProductReturned() {
    AuthTestUtils.requestAs(CONSUMER_BLV_WITHOUT_UID)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", Bur.CODE_99910002.getCode())
        .queryParam("recipientUid", "CHE123456789")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(200);

    wireMock.verifyThat(1, WireMock.getRequestedFor(
        WireMock.urlEqualTo(
            "/tvd/animal-tracing/v1.0/customer/shared-data/localunits/" + Bur.CODE_99910002.getCode()
                + "?dataPackage=TVD_FarmDataV1&recipientUid=CHE123456789")));
  }

  @Test
  void givenAdditionalQueryParametersInRequest_whenProductRequested_thenParametersAreForwardedToProvider() {
    AuthTestUtils.requestAs(CONSUMER_BLV_1)
        .pathParam("productId", PRODUCT_BUR_BASED_POST_VALIDATION.uuid())
        .queryParam("bur", Bur.CODE_99910002.getCode())
        .queryParam("recipientUid", "CHE123456789")
        .queryParam("additionalParam", "dummyParam")
        .when().get(DataTransferController.PATH + "/product/{productId}/data")
        .then()
        .statusCode(200);

    wireMock.verifyThat(1, WireMock.getRequestedFor(
        WireMock.urlEqualTo(
            "/tvd/animal-tracing/v1.0/customer/shared-data/localunits/" + Bur.CODE_99910002.getCode()
                + "?dataPackage=TVD_FarmDataV1&recipientUid=CHE123456789&additionalParam=dummyParam")));
  }
}
