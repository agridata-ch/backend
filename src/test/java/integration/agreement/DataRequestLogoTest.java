package integration.agreement;

import static integration.agreement.DataRequestTestFactory.createDataRequest;
import static integration.agreement.DataRequestTestFactory.createDataRequestAs;
import static integration.agreement.DataRequestTestFactory.createReadyForSigningByConsumerDataRequestFor;
import static integration.agreement.DataRequestTestFactory.getDataRequestDtoBuilder;
import static integration.agreement.DataRequestTestFactory.setStatusAs;
import static integration.agreement.DataRequestTestFactory.updateLogo;
import static integration.agreement.DataRequestTestFactory.updateLogoAs;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.CONSUMER_IP_SUISSE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.DataRequestStateEnum;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.DataRequest;
import io.quarkus.test.junit.QuarkusTest;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class DataRequestLogoTest {

  @Test
  void givenDataRequestInReview_whenLogoIsSubmitted_thenReturnBadRequestBeforeDecoding() {
    String id = createDataRequestAs(getDataRequestDtoBuilder().build(), CONSUMER_BIO_SUISSE).then()
        .statusCode(201).extract().path("id");
    setStatusAs(id, DataRequestStateEnum.IN_REVIEW, CONSUMER_BIO_SUISSE).then().statusCode(200);

    // an undecodable file yields the draft error rather than "Unsupported file type", proving the state is checked first
    updateLogo(id, "test-logo-faulty.jpg")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("Data request with id " + id + " is not in status draft"));
  }

  @Test
  void givenDataRequestToBeSignedByConsumer_whenLogoIsSubmitted_thenReturnBadRequest() {
    String id = createReadyForSigningByConsumerDataRequestFor(CONSUMER_BIO_SUISSE).id().toString();

    updateLogo(id, "test-logo-95kB.png")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("Data request with id " + id + " is not in status draft"));
  }

  @Test
  void givenActivatedDataRequest_whenLogoIsSubmitted_thenReturnBadRequestAndKeepLogo() {
    String logoBefore = getLogoAsBioSuisse(DataRequest.BK68.toString());

    updateLogo(DataRequest.BK68.toString(), "test-logo-95kB.png")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("Data request with id " + DataRequest.BK68 + " is not in status draft"));

    assertThat(getLogoAsBioSuisse(DataRequest.BK68.toString())).isEqualTo(logoBefore);
  }

  @Test
  void givenMissingLogo_whenValidLogoIsSubmitted_thenStatusOk() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    updateLogo(id, "test-logo-95kB.png")
        .then()
        .statusCode(204);
  }

  @Test
  void givenMissingLogo_whenTooLargeLogoIsSubmitted_thenReturnBadRequest() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    updateLogo(id, "test-logo-110kB.png")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("File too large (max 102400 bytes)"));
  }

  @Test
  void givenMissingLogo_whenUnsupportedFileTypeIsSubmitted_thenReturnBadRequest() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    updateLogo(id, "test-logo-50kB.bmp")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("Unsupported file type"));
  }

  @Test
  void givenMissingLogo_whenVeryCompressedButValidLogoIsSubmitted_thenStatusOk() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    updateLogo(id, "test-logo-2048x2048-16bit-compressible.png")
        .then()
        .statusCode(204);
  }

  @Test
  void givenMissingLogo_whenLogoWithTooLargeDimensionsIsSubmitted_thenReturnBadRequest() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    updateLogo(id, "test-logo-3500x3500.jpg")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("Input image dimensions too large"));
  }

  @Test
  void givenDataRequestOfOtherConsumer_whenLogoIsSubmitted_thenReturnNotFoundBeforeDecoding() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    // an undecodable file yields 404 rather than 400, proving ownership is checked before any image processing
    updateLogoAs(id, "test-logo-faulty.jpg", CONSUMER_IP_SUISSE)
        .then()
        .statusCode(404);
  }

  @Test
  void givenNonExistingDataRequest_whenLogoIsSubmitted_thenReturnNotFoundBeforeDecoding() {
    updateLogo(UUID.randomUUID().toString(), "test-logo-faulty.jpg")
        .then()
        .statusCode(404);
  }

  @Test
  void givenMissingLogo_whenFaultyLogoIsSubmitted_thenReturnBadRequest() {
    String id = createDataRequest().then()
        .statusCode(201).extract().path("id");

    updateLogo(id, "test-logo-faulty.jpg")
        .then()
        .statusCode(400)
        .body("debugMessage", equalTo("Unsupported file type"));
  }

  private static String getLogoAsBioSuisse(String id) {
    return AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE).when()
        .get(DataRequestController.PATH_V1 + "/" + id)
        .then()
        .statusCode(200)
        .extract().path("dataConsumerLogoBase64");
  }
}
