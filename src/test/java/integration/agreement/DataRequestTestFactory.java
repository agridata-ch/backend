package integration.agreement;

import static integration.testutils.TestUserEnum.ADMIN;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.PROVIDER_1;
import static io.restassured.http.ContentType.JSON;

import ch.agridata.agreement.controller.ContractRevisionController;
import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.ContractRevisionDto;
import ch.agridata.agreement.dto.DataRequestAdvantageDto;
import ch.agridata.agreement.dto.DataRequestConsumerDisplayNameDto;
import ch.agridata.agreement.dto.DataRequestDescriptionDto;
import ch.agridata.agreement.dto.DataRequestDto;
import ch.agridata.agreement.dto.DataRequestPurposeDto;
import ch.agridata.agreement.dto.DataRequestStateEnum;
import ch.agridata.agreement.dto.DataRequestTitleDto;
import ch.agridata.agreement.dto.DataRequestUpdateDto;
import ch.agridata.agreement.dto.OtpChallengeDto;
import ch.agridata.agreement.dto.SignatureSlotCodeEnum;
import ch.agridata.agreement.dto.SignatureTypeEnum;
import ch.agridata.agreement.dto.VerifyOtpRequestDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers;
import integration.testutils.TestUserEnum;
import io.quarkus.arc.Arc;
import io.restassured.response.Response;
import java.io.File;
import java.nio.file.Files;
import java.util.List;
import java.util.UUID;
import lombok.SneakyThrows;

public class DataRequestTestFactory {
  private static final ObjectMapper MAPPER = new ObjectMapper();

  public static DataRequestUpdateDto.DataRequestUpdateDtoBuilder getPartialDataRequestUpdateDtoBuilder() {
    var advantages = List.of(new DataRequestAdvantageDto[] {
        new DataRequestAdvantageDto("Vermeiden von Mehreingaben", "Éviter les saisies multiples", "Evitare inserimenti multipli"),
        new DataRequestAdvantageDto("Komfortable Erneuerung der Mitgliedschaft", "Renouvellement pratique de l'adhésion",
            "Comodo rinnovo dell'iscrizione")});
    return DataRequestUpdateDto.builder()
        .description(DataRequestDescriptionDto.builder().de("Beschreibung lang genug").build())
        .purpose(new DataRequestPurposeDto(
            "<p>Zweck mit <strong>fett</strong>, <em>kursiv</em> und <u>unterstrichen</u>.</p>"
                + "<p>Zeile eins<br>Zeile zwei<br><br>Zeile vier<br/><br/><br/>Zeile sieben</p>"
                + "<ul><li><p>Punkt eins</p></li><li><p>Punkt zwei</p></li></ul>"
                + "<ol><li><p>Schritt eins</p></li><li><p>Schritt zwei</p></li></ol>"
                + "<ol start=\"3\"><li><p>Schritt drei</p></li></ol>",
            "<p>But avec <strong>gras</strong>, <em>italique</em> et <u>souligné</u>.</p>"
                + "<p>Ligne un<br>Ligne deux<br><br>Ligne quatre<br/><br/><br/>Ligne sept</p>"
                + "<ul><li><p>Point un</p></li></ul><ol><li><p>Etape un</p></li></ol>"
                + "<ol start=\"2\"><li><p>Etape deux</p></li></ol>",
            "<p>Scopo con <strong>grassetto</strong>, <em>corsivo</em> e <u>sottolineato</u>.</p>"
                + "<p>Riga uno<br>Riga due<br><br>Riga quattro<br/><br/><br/>Riga sette</p>"
                + "<ul><li><p>Punto uno</p></li></ul><ol><li><p>Passo uno</p></li></ol>"
                + "<ol start=\"2\"><li><p>Passo due</p></li></ol>"))
        .products(List.of(TestDataIdentifiers.DataProduct.UUID_085E4B72.uuid()))
        .dataConsumerCity("Bern")
        .dataConsumerCountry("CH")
        .dataConsumerZip("3008")
        .dataConsumerStreet("Musterstrasse 1")
        .contactPhoneNumber("+41 79 123 45 67")
        .contactEmailAddress("email@test.com")
        .advantages(advantages);
  }

  public static DataRequestUpdateDto.DataRequestUpdateDtoBuilder getDataRequestDtoBuilder() {
    return getPartialDataRequestUpdateDtoBuilder()
        .title(new DataRequestTitleDto("Anfrage Titel", "Titre demande", "Titolo richiesta"))
        .targetGroup("Test Zielgruppe")
        .description(
            new DataRequestDescriptionDto("Beschreibung lang genug", "Description assez longue",
                "Descrizione abbastanza lunga"))
        .dataConsumerDisplayName(new DataRequestConsumerDisplayNameDto("Test Consumer", "Consommateur test", "Consumatore test"));
  }

  @SneakyThrows
  public static Response createDataRequest() {
    return createDataRequestAs(getPartialDataRequestUpdateDtoBuilder().build(), CONSUMER_BIO_SUISSE);
  }

  @SneakyThrows
  public static Response createDataRequestAs(TestUserEnum user) {
    return createDataRequestAs(getPartialDataRequestUpdateDtoBuilder().build(), user);
  }

  @SneakyThrows
  public static Response createDataRequestAs(DataRequestUpdateDto dto, TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(dto))
        .when()
        .post(DataRequestController.PATH_V1);
  }


  public static Response updateDataRequest(String requestId, DataRequestUpdateDto dto) {
    return updateDataRequestAs(requestId, dto, CONSUMER_BIO_SUISSE);
  }

  @SneakyThrows
  public static Response updateDataRequestAs(String requestId, DataRequestUpdateDto dto, TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(dto))
        .when()
        .put(DataRequestController.PATH_V1 + "/" + requestId);
  }

  @SneakyThrows
  public static Response setStatusAs(String requestId, DataRequestStateEnum stateCode, TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(stateCode))
        .when()
        .put(DataRequestController.PATH_V1 + "/" + requestId + "/status");
  }

  @SneakyThrows
  public static Response requestOtpChallengeAs(String contractRevisionId, SignatureSlotCodeEnum slotCode, TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .pathParam("id", contractRevisionId)
        .pathParam("slotCode", slotCode.name())
        .post(ContractRevisionController.PATH + "/{id}/signatures/{slotCode}/otp-challenges");
  }

  @SneakyThrows
  public static Response verifyOtpChallenge(
      String contractRevisionId,
      SignatureSlotCodeEnum slotCode,
      UUID challengeId,
      String otpCode,
      TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .contentType("application/json")
        .pathParam("id", contractRevisionId)
        .pathParam("slotCode", slotCode.name())
        .pathParam("challengeId", challengeId.toString())
        .body(new VerifyOtpRequestDto(otpCode))
        .when()
        .post(ContractRevisionController.PATH + "/{id}/signatures/{slotCode}/otp-challenges/{challengeId}/verification");
  }

  @SneakyThrows
  public static Response updateValidRedirectUriRegex(String requestId, String regex, TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(java.util.Map.of("validRedirectUriRegex", regex)))
        .when()
        .put(DataRequestController.PATH_V1 + "/" + requestId + "/valid-redirect-uri-regex");
  }

  public static Response updateLogo(String requestId, String logoFileName) {
    return updateLogoAs(requestId, logoFileName, CONSUMER_BIO_SUISSE);
  }

  @SneakyThrows
  public static Response updateLogoAs(String requestId, String logoFileName, TestUserEnum user) {
    File logo = new File("src/test/resources/data-request-logos/" + logoFileName);
    return AuthTestUtils.requestAs(user).given()
        .multiPart("logo", logo, Files.probeContentType(logo.toPath()))
        .when()
        .put(DataRequestController.PATH_V1 + "/" + requestId + "/logo/");
  }

  public static DataRequestDto createReadyForSigningByConsumerDataRequestFor(TestUserEnum consumer) {
    Response createResponse = createDataRequestAs(getDataRequestDtoBuilder().build(), consumer);
    DataRequestDto created = createResponse.as(DataRequestDto.class);
    String requestId = created.id().toString();
    setStatusAs(requestId, DataRequestStateEnum.IN_REVIEW, consumer);
    Response toBeSignedResponse = setStatusAs(requestId, DataRequestStateEnum.TO_BE_SIGNED_BY_CONSUMER, ADMIN);
    return toBeSignedResponse.as(DataRequestDto.class);
  }

  @SneakyThrows
  public static Response setSignatureType(UUID requestId, SignatureTypeEnum signatureType, TestUserEnum user) {
    return AuthTestUtils.requestAs(user).given()
        .contentType(JSON)
        .body(MAPPER.writeValueAsString(signatureType))
        .when()
        .put(DataRequestController.PATH_V1 + "/" + requestId + "/signature-type");
  }

  public static DataRequestDto createReadyForSigningByProviderDataRequest(TestUserEnum consumer1, TestUserEnum consumer2) {
    DataRequestDto dataRequest = createReadyForSigningByConsumerDataRequestFor(consumer1);
    String revisionId2 =
        signContractRevision(dataRequest.currentContractRevisionId(), consumer1, SignatureSlotCodeEnum.DATA_CONSUMER_01).then().extract()
            .path("id");
    signContractRevision(UUID.fromString(revisionId2), consumer2, SignatureSlotCodeEnum.DATA_CONSUMER_02);
    return setStatusAs(dataRequest.id().toString(), DataRequestStateEnum.TO_BE_SIGNED_BY_PROVIDER, consumer1).as(DataRequestDto.class);
  }

  public static Response createReadyForActivatingDataRequest(TestUserEnum consumer1, TestUserEnum consumer2, TestUserEnum provider1,
                                                             TestUserEnum provider2) {
    var dataRequest = createReadyForSigningByProviderDataRequest(consumer1, consumer2);
    UUID revisionId2 = signContractRevision(dataRequest.currentContractRevisionId(), provider1, SignatureSlotCodeEnum.DATA_PROVIDER_01)
        .then().extract().as(ContractRevisionDto.class).id();
    signContractRevision(revisionId2, provider2, SignatureSlotCodeEnum.DATA_PROVIDER_02);
    return setStatusAs(dataRequest.id().toString(), DataRequestStateEnum.TO_BE_ACTIVATED, PROVIDER_1);
  }

  public static DataRequestDto createActiveDataRequest(TestUserEnum consumer1, TestUserEnum consumer2, TestUserEnum provider1,
                                                       TestUserEnum provider2) {
    var dataRequest = createReadyForActivatingDataRequest(consumer1, consumer2, provider1, provider2).as(DataRequestDto.class);
    return setStatusAs(dataRequest.id().toString(), DataRequestStateEnum.ACTIVE, ADMIN).as(DataRequestDto.class);
  }

  public static void prepareOtpChallengeForFixedCode(UUID challengeId) {
    OtpTestHelper otpTestHelper = Arc.container().instance(OtpTestHelper.class).get();
    otpTestHelper.overrideOtpHashForCode(challengeId, OtpTestHelper.FIXED_OTP_CODE);
  }

  public static Response signContractRevision(UUID contractRevisionId, TestUserEnum user, SignatureSlotCodeEnum slot) {
    OtpChallengeDto challenge1 = requestOtpChallengeAs(contractRevisionId.toString(), slot, user)
        .as(OtpChallengeDto.class);

    OtpTestHelper otpTestHelper = Arc.container().instance(OtpTestHelper.class).get();
    otpTestHelper.overrideOtpHashForCode(challenge1.challengeId(), OtpTestHelper.FIXED_OTP_CODE);

    return verifyOtpChallenge(
        contractRevisionId.toString(),
        slot,
        challenge1.challengeId(),
        OtpTestHelper.FIXED_OTP_CODE,
        user
    );
  }

  public static UUID createContractRevisionAndReturnId() {
    return createReadyForSigningByConsumerDataRequestFor(CONSUMER_BIO_SUISSE).currentContractRevisionId();
  }
}
