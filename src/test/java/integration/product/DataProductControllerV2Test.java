package integration.product;

import static integration.testutils.TestDataIdentifiers.DataProvider.UUID_61404B83;
import static integration.testutils.TestDataIdentifiers.DataProvider.UUID_E37B148B;
import static integration.testutils.TestDataIdentifiers.DataSourceSystem.UUID_4CCBfA06;
import static integration.testutils.TestDataIdentifiers.DataSourceSystem.UUID_5335D715;
import static integration.testutils.TestDataIdentifiers.RestClient.UUID_1C438FA1;
import static integration.testutils.TestDataIdentifiers.RestClient.UUID_5D3A4A87;
import static integration.testutils.TestDataIdentifiers.RestClient.UUID_B1398C9D;
import static integration.testutils.TestUserEnum.ADMIN;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.PROVIDER_1;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ch.agridata.aws.api.PdfStorageApi;
import ch.agridata.common.dto.LinkDto;
import ch.agridata.product.controller.DataProductControllerV2;
import ch.agridata.product.dto.DataProductDescriptionDto;
import ch.agridata.product.dto.DataProductDocumentMetadataDto;
import ch.agridata.product.dto.DataProductDto;
import ch.agridata.product.dto.DataProductExtendedDescriptionDto;
import ch.agridata.product.dto.DataProductNameDto;
import ch.agridata.product.dto.DataProductStateEnum;
import ch.agridata.product.dto.DataProductUpdateDto;
import ch.agridata.product.dto.DocumentScanStatusEnum;
import ch.agridata.product.dto.FlowCodeEnum;
import ch.agridata.product.dto.RestClientMethodCodeEnum;
import ch.agridata.product.persistence.DataProductDocumentEntity;
import ch.agridata.product.persistence.DataProductDocumentRepository;
import ch.agridata.product.service.DataProductDocumentScanService;
import com.fasterxml.jackson.databind.ObjectMapper;
import integration.testutils.AuthTestUtils;
import integration.testutils.PdfTestUtils;
import integration.testutils.TestDataIdentifiers;
import integration.testutils.TestUserEnum;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.MediaType;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.SneakyThrows;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.jackson.nullable.JsonNullableModule;

@QuarkusTest
class DataProductControllerV2Test {
  @ConfigProperty(name = "quarkus.rest-client.agis-api.url")
  String agisApiUrl;

  private static final ObjectMapper MAPPER = new ObjectMapper().registerModule(new JsonNullableModule());
  private static final byte[] SAMPLE_PDF = PdfTestUtils.createSinglePagePdf();

  // The GuardDutyScanSimulator is local-profile only and scans on a 3s schedule, so it is unsuitable for tests.
  // PdfStorageApi is mocked to stand in for S3 (upload/download). DataProductDocumentScanService is mocked so an upload
  // does not spawn a long-lived background scan-poll thread; such threads outlive the request context and later fail to
  // resolve request-scoped/config beans, spamming warnings. The document scan status is instead set directly via the
  // repository with forceScanStatus.
  @InjectMock
  PdfStorageApi pdfStorageApi;

  @InjectMock
  DataProductDocumentScanService dataProductDocumentScanService;

  @Inject
  DataProductDocumentRepository documentRepository;

  @Test
  void givenAdminUser_whenGetPaginatedProducts_thenReturnsPagedResults() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items.size()", greaterThan(0))
        .body("totalItems", greaterThan(0))
        .body("totalPages", greaterThan(0))
        .body("currentPage", equalTo(0))
        .body("pageSize", greaterThanOrEqualTo(1))
        .body("items[0].id?.toString().length() > 0", is(true))
        .body("items[0].name?.toString().length() > 0", is(true));
  }

  @Test
  void givenProviderUser_whenGetPaginatedProducts_thenReturnsPagedResults() {
    RequestSpecification provider = AuthTestUtils.requestAs(PROVIDER_1);

    provider.when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items", is(org.hamcrest.Matchers.notNullValue()))
        .body("totalItems", greaterThanOrEqualTo(0))
        .body("totalPages", greaterThanOrEqualTo(0))
        .body("currentPage", equalTo(0));
  }

  @Test
  void givenConsumerUser_whenGetPaginatedProducts_thenReturnsForbidden() {
    RequestSpecification consumer = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE);

    consumer.when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(403);
  }

  @Test
  void givenAdminUser_whenGetPaginatedProductsWithPageSize_thenRespectsPageSize() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("size", 5)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("pageSize", equalTo(5))
        .body("items.size()", greaterThanOrEqualTo(0));
  }

  @Test
  void givenAdminUser_whenGetPaginatedProductsWithPageNumber_thenReturnsCorrectPage() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("page", 1)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("currentPage", equalTo(1));
  }

  @Test
  void givenAdminUser_whenGetPaginatedProductsWithInvalidSortField_thenReturnsBadRequest() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("sortBy", "invalidField")
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(400);
  }

  @Test
  void givenAdmin_whenSortByAscendingProductName_thenReturns200() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("sortBy", "productName")
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items.size()", greaterThan(0))
        .body("items[0].name.de", equalTo("01 Lebensmittelsicherheit (pflanzliche Primärproduktion)"));
  }

  @Test
  void givenAdmin_whenSortByDescendingProductName_thenReturns200() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("sortBy", "-productName")
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items.size()", greaterThan(0))
        .body("items[0].name.de", equalTo("Ziegendetail Zucht"));
  }

  @Test
  void givenAdmin_whenLanguageIt_thenReturns200() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("language", "it")
        .queryParam("sortBy", "productName")
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items[0].name.it", equalTo("01 Sicurezza alimentare (produzione primaria animale)"));
  }

  @Test
  void givenAdmin_whenSortByEmpty_thenReturns200() {
    RequestSpecification admin = AuthTestUtils.requestAs(ADMIN);

    admin.queryParam("sortBy", "")
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200);
  }

  @Test
  void givenAdmin_whenFilterByDataSourceSystemId_thenReturnsOnlyProductsOfThatSystem() {
    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataSourceSystemId:" + UUID_5335D715)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items.size()", greaterThan(0))
        .body("items.dataSourceSystem.id", everyItem(equalTo(UUID_5335D715.toString())));
  }

  @Test
  void givenAdmin_whenFilterByTwoDataSourceSystemIds_thenCombinesThemWithOr() {
    int agisCount = countFilteredProducts("dataSourceSystemId:" + UUID_5335D715);
    int tvdCount = countFilteredProducts("dataSourceSystemId:" + UUID_4CCBfA06);

    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataSourceSystemId:" + UUID_5335D715 + "," + UUID_4CCBfA06)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("totalItems", equalTo(agisCount + tvdCount));
  }

  @Test
  void givenAdmin_whenFilterByDataProviderId_thenReturnsOnlyProductsOfThatProvider() {
    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataProviderId:" + UUID_E37B148B)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("items.size()", greaterThan(0))
        .body("items.dataSourceSystem.dataProvider.id", everyItem(equalTo(UUID_E37B148B.toString())));
  }

  @Test
  void givenAdmin_whenFilterOnTwoColumns_thenCombinesThemWithAnd() {
    // The AGIS source system belongs to this provider, so the second filter does not narrow the result.
    int agisCount = countFilteredProducts("dataSourceSystemId:" + UUID_5335D715);
    assertThat(agisCount).isPositive();

    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataSourceSystemId:" + UUID_5335D715 + ";dataProviderId:" + UUID_61404B83)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("totalItems", equalTo(agisCount));

    // The TVD source system belongs to another provider, so the two filters together match nothing.
    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataSourceSystemId:" + UUID_4CCBfA06 + ";dataProviderId:" + UUID_61404B83)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("totalItems", equalTo(0));
  }

  @Test
  void givenAdmin_whenFilterParamIsRepeated_thenCombinesThemWithAnd() {
    int agisCount = countFilteredProducts("dataSourceSystemId:" + UUID_5335D715);

    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataSourceSystemId:" + UUID_5335D715)
        .queryParam("filter", "dataProviderId:" + UUID_61404B83)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("totalItems", equalTo(agisCount));

    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", "dataSourceSystemId:" + UUID_4CCBfA06)
        .queryParam("filter", "dataProviderId:" + UUID_61404B83)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .body("totalItems", equalTo(0));
  }

  @ParameterizedTest
  @ValueSource(strings = {
      "unsupportedColumn:" + "5335d715-e95c-4777-a424-ab73f2ff5618",
      "dataSourceSystemId",
      "dataSourceSystemId:",
      "dataSourceSystemId:not-a-uuid"
  })
  void givenAdmin_whenFilterIsInvalid_thenReturnsBadRequest(String filter) {
    AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", filter)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(400);
  }

  private static int countFilteredProducts(String filter) {
    return AuthTestUtils.requestAs(ADMIN)
        .queryParam("filter", filter)
        .when()
        .get(DataProductControllerV2.PATH)
        .then()
        .statusCode(200)
        .extract()
        .path("totalItems");
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenProviderAndFilledDataProductUpdate_whenAddNewDataProductDraft_thenReturnsDataProduct(TestUserEnum user) {
    var agisDataSourceSystemId = UUID_5335D715.uuid();
    var agisRestClientId = UUID_5D3A4A87.uuid();
    DataProductUpdateDto requestDataProductUpdate = getDataProductUpdateDto(agisDataSourceSystemId, agisRestClientId);

    DataProductDto responseDataProductDto = AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(201)
        .extract().as(DataProductDto.class);

    assertThat(responseDataProductDto.id()).isNotNull();
    assertThat(responseDataProductDto.dataSourceSystem().id()).isEqualTo(requestDataProductUpdate.dataSourceSystemId().get());
    assertThat(responseDataProductDto.name().de()).isEqualTo(requestDataProductUpdate.name().get().de());
    assertThat(responseDataProductDto.description().de()).isEqualTo(requestDataProductUpdate.description().get().de());
    assertThat(responseDataProductDto.links()).isEqualTo(requestDataProductUpdate.links().get());
    assertThat(responseDataProductDto.extendedDescription().it()).isEqualTo(requestDataProductUpdate.extendedDescription().get().it());
    assertThat(responseDataProductDto.stateCode()).isEqualTo(DataProductStateEnum.DRAFT);
    assertThat(responseDataProductDto.flowCode()).isEqualTo(requestDataProductUpdate.flowCode().get());
    assertThat(responseDataProductDto.restClient().id()).isEqualTo(requestDataProductUpdate.restClientId().get());
    assertThat(responseDataProductDto.restClientMethodCode()).isEqualTo(requestDataProductUpdate.restClientMethodCode().get());
    assertThat(responseDataProductDto.restClientPathTemplate()).isEqualTo(requestDataProductUpdate.restClientPathTemplate().get());
    assertThat(responseDataProductDto.restClientRequestTemplate()).isEqualTo(requestDataProductUpdate.restClientRequestTemplate().get());
  }

  @SneakyThrows
  @ParameterizedTest
  @CsvSource({"PROVIDER_1, true", "PROVIDER_1, false", "ADMIN, true", "ADMIN, false"})
  void givenConsentRequired_whenAddDataProductDraft_thenValuePersisted(TestUserEnum user, boolean consentRequired) {
    DataProductUpdateDto requestDataProductUpdate = DataProductUpdateDto.builder()
        .consentRequired(JsonNullable.of(consentRequired))
        .build();

    DataProductDto responseDataProductDto = AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(201)
        .extract().as(DataProductDto.class);

    assertThat(responseDataProductDto.consentRequired()).isEqualTo(consentRequired);
  }

  @SneakyThrows
  @ParameterizedTest
  @CsvSource({"PROVIDER_1, true", "PROVIDER_1, false", "ADMIN, true", "ADMIN, false"})
  void givenPaymentRequired_whenAddDataProductDraft_thenValuePersisted(TestUserEnum user, boolean paymentRequired) {
    DataProductDescriptionDto pricingBasis = paymentRequired
        ? new DataProductDescriptionDto("<p>Gebühren Deutsch</p>", "<p>Redevances Francais</p>", "<p>Tassazione Italiano</p>")
        : null;
    DataProductUpdateDto requestDataProductUpdate = DataProductUpdateDto.builder()
        .paymentRequired(JsonNullable.of(paymentRequired))
        .pricingBasis(JsonNullable.of(pricingBasis))
        .build();

    DataProductDto responseDataProductDto = AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(201)
        .extract().as(DataProductDto.class);

    assertThat(responseDataProductDto.paymentRequired()).isEqualTo(paymentRequired);
    if (paymentRequired) {
      assertThat(responseDataProductDto.pricingBasis().de()).isEqualTo(pricingBasis.de());
    } else {
      assertThat(responseDataProductDto.pricingBasis()).isNull();
    }
  }

  private static DataProductUpdateDto getDataProductUpdateDto(UUID dataSourceSystemId, UUID restClientId) {
    return DataProductUpdateDto.builder()
        .dataSourceSystemId(JsonNullable.of(dataSourceSystemId))
        .name(JsonNullable.of(new DataProductNameDto("Name Deutsch", "Nom Francais", "Nome Italiano")))
        .description(JsonNullable.of(new DataProductDescriptionDto("Beschreibung Deutsch", "Desciption Francais", "Descriptione Italiano")))
        .links(JsonNullable.of(
            List.of(new LinkDto("https://example1.com", "Example Link 1"), new LinkDto("https://example2.com", "Example Link 2"))))
        .extendedDescription(JsonNullable.of(new DataProductExtendedDescriptionDto("", "", "<p>Descrizione tecnica italiano</p>")))
        .restClientId(JsonNullable.of(restClientId))
        .flowCode(JsonNullable.of(FlowCodeEnum.UNBOUND_BUR_BASED_POST_VALIDATION))
        .restClientPathTemplate(JsonNullable.of("path/template"))
        .restClientChangeDetectionPathTemplate(JsonNullable.of("change/detection/path/template"))
        .restClientMethodCode(JsonNullable.of(RestClientMethodCodeEnum.GET))
        .restClientRequestTemplate(JsonNullable.of("{\"someKey\":\"someValue\"}"))
        .build();
  }

  @SneakyThrows
  @Test
  void givenProviderAndEmptyDataProductUpdate_whenAddNewDataProductDraft_thenReturnDataProductDto() {
    DataProductUpdateDto requestDataProductUpdate = DataProductUpdateDto.builder().build();
    AuthTestUtils.requestAs(PROVIDER_1)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(201);
  }

  @SneakyThrows
  @ParameterizedTest
  @CsvSource({
      "PROVIDER_1, consentRequired",
      "PROVIDER_1, paymentRequired",
      "ADMIN, consentRequired",
      "ADMIN, paymentRequired"
  })
  void givenBooleanFieldExplicitlyNull_whenAddNewDataProductDraft_thenBadRequest(TestUserEnum user, String field) {
    // Both map to a boolean primitive on the entity. Omitting them on a draft is fine, but sending an explicit null must not reach the
    // mapper, where it would unbox into a NullPointerException.
    var builder = DataProductUpdateDto.builder();
    if ("consentRequired".equals(field)) {
      builder.consentRequired(JsonNullable.of(null));
    } else {
      builder.paymentRequired(JsonNullable.of(null));
    }

    AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(builder.build()))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString(field));
  }

  @SneakyThrows
  @ParameterizedTest
  @CsvSource({
      "PROVIDER_1, consentRequired",
      "PROVIDER_1, paymentRequired",
      "ADMIN, consentRequired",
      "ADMIN, paymentRequired"
  })
  void givenBooleanFieldExplicitlyNull_whenUpdateDataProductDraft_thenBadRequest(TestUserEnum user, String field) {
    UUID productId = createDraft(user, getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid()));

    var builder = DataProductUpdateDto.builder();
    if ("consentRequired".equals(field)) {
      builder.consentRequired(JsonNullable.of(null));
    } else {
      builder.paymentRequired(JsonNullable.of(null));
    }

    AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(builder.build()))
        .when()
        .put(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString(field));
  }

  @SneakyThrows
  @Test
  void givenProviderAndDataSourceSystemOfAnotherProvider_whenAddNewDataProductDraft_thenReturnNotFound() {
    var tvdDataSourceSystemId = UUID_4CCBfA06.uuid();
    DataProductUpdateDto requestDataProductUpdate = DataProductUpdateDto.builder()
        .dataSourceSystemId(JsonNullable.of(tvdDataSourceSystemId))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(404);
  }

  @SneakyThrows
  @Test
  void givenProviderAndRestClientOfAnotherProvider_whenAddNewDataProductDraft_thenReturnNotFound() {
    var tvdRestClientId = UUID_1C438FA1.uuid();
    DataProductUpdateDto requestDataProductUpdate = DataProductUpdateDto.builder()
        .restClientId(JsonNullable.of(tvdRestClientId))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(404);
  }

  @SneakyThrows
  @Test
  void givenAdminAndRestClientAndDataSourceSystemFromDifferentProviders_whenAddNewDataProductDraft_thenReturnBadRequest() {
    var agisDataSourceSystemId = UUID_5335D715.uuid();
    var tvdRestClientId = UUID_1C438FA1.uuid();
    DataProductUpdateDto requestDataProductUpdate = DataProductUpdateDto.builder()
        .dataSourceSystemId(JsonNullable.of(agisDataSourceSystemId))
        .restClientId(JsonNullable.of(tvdRestClientId))
        .build();

    AuthTestUtils.requestAs(ADMIN)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDataProductUpdate))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveDataProduct_whenUpdateDataProduct_thenReturnBadRequest(TestUserEnum user) {
    UUID activeProductId = TestDataIdentifiers.DataProduct.UUID_085E4B72.uuid();
    DataProductUpdateDto requestDto = DataProductUpdateDto.builder().build();
    AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(requestDto))
        .when()
        .put(DataProductControllerV2.PATH + "/" + activeProductId)
        .then()
        .statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenDraftDataProduct_whenUpdateDataProduct_thenReturnDataProduct(TestUserEnum user) {
    DataProductUpdateDto existingDataProductRequest = DataProductUpdateDto.builder().build();
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(user).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(existingDataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    DataProductUpdateDto updateRequest = DataProductUpdateDto.builder()
        .name(JsonNullable.of(new DataProductNameDto("Name Deutsch", "Nom Francais", "Nome Italiano")))
        .build();
    DataProductDto updatedDataProduct = AuthTestUtils.requestAs(user).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(updateRequest)).when().put(DataProductControllerV2.PATH + "/" + existingDataProduct.id()).then()
        .statusCode(200).extract().as(DataProductDto.class);

    assertThat(updatedDataProduct.name().de()).isEqualTo(updateRequest.name().get().de());
  }

  @SneakyThrows
  @ParameterizedTest
  @ValueSource(strings = {"pricingBasis", "extendedDescription"})
  void givenDraftAndEditorHtmlInRichTextField_whenPatch_thenOk(String field) {
    UUID existingProductId = createEmptyDraft(PROVIDER_1);
    var html = "<p><strong>fett</strong><br><em>kursiv</em></p><ol start=\"2\"><li><p>zwei</p></li></ol>";

    AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(Map.of(field, Map.of("de", html))))
        .when().patch(DataProductControllerV2.PATH + "/" + existingProductId)
        .then().statusCode(200);
  }

  @SneakyThrows
  @ParameterizedTest
  @ValueSource(strings = {"pricingBasis", "extendedDescription"})
  void givenDraftAndDisallowedHtmlInRichTextField_whenPatch_thenBadRequest(String field) {
    UUID existingProductId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(Map.of(field, Map.of("de", "<p onclick=\"alert(1)\">x</p>"))))
        .when().patch(DataProductControllerV2.PATH + "/" + existingProductId)
        .then()
        .statusCode(400)
        .body("message", equalTo("Validation failed"))
        .body("debugMessage", containsString(field))
        .body("debugMessage", containsString("must only contain the allowed rich-text elements"));
  }

  @SneakyThrows
  @Test
  void givenDraftAndDisallowedHtmlInPlainTextDescription_whenPatch_thenOk() {
    UUID existingProductId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(Map.of("description", Map.of("de", "<p onclick=\"alert(1)\">x</p>"))))
        .when().patch(DataProductControllerV2.PATH + "/" + existingProductId)
        .then().statusCode(200);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenDraftAndTooManyLinks_whenPath_thenBadRequest(TestUserEnum user) {
    UUID existingProductId = createEmptyDraft(user);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .links(JsonNullable.of(Collections.nCopies(6, new LinkDto("https://test", "test"))))
        .build();

    AuthTestUtils.requestAs(user).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(updateDto)).when().patch(DataProductControllerV2.PATH + "/" + existingProductId)
        .then().statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenValidDataProductDraft_whenActivateDataProduct_thenReturnDataProduct(TestUserEnum user) {
    var agisDataSourceSystemId = UUID_5335D715.uuid();
    var agisRestClientId = UUID_5D3A4A87.uuid();
    DataProductUpdateDto dataProductRequest = getDataProductUpdateDto(agisDataSourceSystemId, agisRestClientId);
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(user).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);

    DataProductDto updatedDataProduct = activateDataProduct(user, existingDataProduct.id()).then().statusCode(200).extract()
        .as(DataProductDto.class);

    assertThat(updatedDataProduct.stateCode()).isEqualTo(DataProductStateEnum.ACTIVE);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenInvalidDataProductDraft_whenActivateDataProduct_thenReturnBadRequest(TestUserEnum user) {
    DataProductUpdateDto dataProductRequest = DataProductUpdateDto.builder().build();
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(user).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);

    activateDataProduct(user, existingDataProduct.id()).then().statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveDataProduct_whenActivateDataProduct_thenReturnBadRequest(TestUserEnum user) {
    UUID activeDataProductUid = TestDataIdentifiers.DataProduct.UUID_085E4B72.uuid();

    activateDataProduct(user, activeDataProductUid).then().statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = ch.agridata.product.persistence.DocumentScanStatusEnum.class, names = {"PENDING_SCAN", "REJECTED", "SCAN_FAILED"})
  void givenDraftWithUnscannedDocument_whenActivate_thenBadRequest(ch.agridata.product.persistence.DocumentScanStatusEnum scanStatus) {
    var agisDataSourceSystemId = UUID_5335D715.uuid();
    var agisRestClientId = UUID_5D3A4A87.uuid();
    DataProductUpdateDto dataProductRequest = getDataProductUpdateDto(agisDataSourceSystemId, agisRestClientId);
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, existingDataProduct.id(), "report.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), scanStatus);

    activateDataProduct(PROVIDER_1, existingDataProduct.id()).then().statusCode(400);
  }

  @SneakyThrows
  @Test
  void givenDraftWithAvailableDocument_whenActivate_thenActivated() {
    var agisDataSourceSystemId = UUID_5335D715.uuid();
    var agisRestClientId = UUID_5D3A4A87.uuid();
    DataProductUpdateDto dataProductRequest = getDataProductUpdateDto(agisDataSourceSystemId, agisRestClientId);
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, existingDataProduct.id(), "report.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.AVAILABLE);

    DataProductDto activated = activateDataProduct(PROVIDER_1, existingDataProduct.id()).then().statusCode(200).extract()
        .as(DataProductDto.class);

    assertThat(activated.stateCode()).isEqualTo(DataProductStateEnum.ACTIVE);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PRODUCER_A", "CONSUMER_BIO_SUISSE", "SUPPORT"})
  void givenActiveProductWithAvailableDocument_whenProducerConsumerOrSupportGetsDocuments_thenReturnMetadataAndContent(TestUserEnum user) {
    var dataProductRequest = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_5D3A4A87.uuid());
    DataProductDto product = AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, product.id(), "report.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.AVAILABLE);
    activateDataProduct(PROVIDER_1, product.id()).then().statusCode(200);

    AuthTestUtils.requestAs(user).when().get(DataProductControllerV2.PATH + "/" + product.id() + "/documents")
        .then().statusCode(200)
        .body("size()", equalTo(1))
        .body("[0].id", equalTo(document.id().toString()));
    AuthTestUtils.requestAs(user)
        .when().get(DataProductControllerV2.PATH + "/" + product.id() + "/documents/" + document.id() + "/download")
        .then().statusCode(200);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PRODUCER_A", "CONSUMER_BIO_SUISSE", "SUPPORT"})
  void givenDraftProductWithDocument_whenProducerConsumerOrSupportGetsDocuments_thenNotFound(TestUserEnum user) {
    UUID productId = createEmptyDraft(PROVIDER_1);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, productId, "report.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.AVAILABLE);

    AuthTestUtils.requestAs(user).when().get(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then().statusCode(404);
    AuthTestUtils.requestAs(user)
        .when().get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id() + "/download")
        .then().statusCode(404);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenAccessibleDraftDataProduct_whenGetDataProduct_thenReturnDataProduct(TestUserEnum user) {
    DataProductUpdateDto dataProductRequest =
        DataProductUpdateDto.builder().restClientPathTemplate(JsonNullable.of("/test")).restClientId(JsonNullable.of(UUID_B1398C9D.uuid()))
            .build();
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(PROVIDER_1).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    DataProductDto fetchedDataProduct =
        AuthTestUtils.requestAs(user).when().get(DataProductControllerV2.PATH + "/" + existingDataProduct.id()).then().statusCode(200)
            .extract().as(DataProductDto.class);
    assertThat(fetchedDataProduct.restClientPathTemplate()).isEqualTo(existingDataProduct.restClientPathTemplate());
    assertThat(fetchedDataProduct.restClient().url()).isEqualTo(agisApiUrl);
  }

  @SneakyThrows
  @Test
  void givenProviderAndInaccessibleDataProduct_whenGetDataProduct_thenReturnNotFound() {
    DataProductUpdateDto dataProductRequest = DataProductUpdateDto.builder().restClientPathTemplate(JsonNullable.of("/test")).build();
    DataProductDto existingDataProduct = AuthTestUtils.requestAs(ADMIN).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    AuthTestUtils.requestAs(PROVIDER_1).when().get(DataProductControllerV2.PATH + "/" + existingDataProduct.id()).then().statusCode(404);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PRODUCER_A", "CONSUMER_BIO_SUISSE", "SUPPORT"})
  void givenActiveDataProduct_whenGetDataProductAsProducerConsumerOrSupport_thenReturnDataProduct(TestUserEnum user) {
    UUID activeProductId = TestDataIdentifiers.DataProduct.UUID_085E4B72.uuid();
    DataProductDto fetchedDataProduct =
        AuthTestUtils.requestAs(user).when().get(DataProductControllerV2.PATH + "/" + activeProductId).then().statusCode(200)
            .extract().as(DataProductDto.class);
    assertThat(fetchedDataProduct.id()).isEqualTo(activeProductId);
    assertThat(fetchedDataProduct.stateCode()).isEqualTo(DataProductStateEnum.ACTIVE);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PRODUCER_A", "CONSUMER_BIO_SUISSE", "SUPPORT"})
  void givenDraftDataProduct_whenGetDataProductAsProducerConsumerOrSupport_thenReturnNotFound(TestUserEnum user) {
    DataProductUpdateDto dataProductRequest = DataProductUpdateDto.builder().restClientPathTemplate(JsonNullable.of("/test")).build();
    DataProductDto draftDataProduct = AuthTestUtils.requestAs(ADMIN).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dataProductRequest)).when().post(DataProductControllerV2.PATH)
        .then().statusCode(201).extract().as(DataProductDto.class);
    AuthTestUtils.requestAs(user).when().get(DataProductControllerV2.PATH + "/" + draftDataProduct.id())
        .then().statusCode(404);
  }

  @Test
  void givenProviderOwnsProduct_whenUploadValidPdf_thenCreatedWithPendingScan() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, productId, "report.pdf", SAMPLE_PDF);

    assertThat(document.id()).isNotNull();
    assertThat(document.fileName()).isEqualTo("report.pdf");
    assertThat(document.sizeBytes()).isEqualTo((long) SAMPLE_PDF.length);
    assertThat(document.scanStatus()).isEqualTo(DocumentScanStatusEnum.PENDING_SCAN);
  }

  @Test
  void givenAdmin_whenUploadValidPdf_thenCreated() {
    UUID productId = createEmptyDraft(ADMIN);

    DataProductDocumentMetadataDto document = uploadDocument(ADMIN, productId, "admin.pdf", SAMPLE_PDF);

    assertThat(document.id()).isNotNull();
  }

  @Test
  void givenMissingMultipartPart_whenUpload_thenBadRequest() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("wrongPart", "report.pdf", SAMPLE_PDF, "application/pdf")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(400);
  }

  @Test
  void givenNonPdfContent_whenUpload_thenBadRequest() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("document", "report.pdf", "not-a-pdf".getBytes(StandardCharsets.UTF_8), "application/pdf")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(400);
  }

  @Test
  void givenPdfPrefixWithInvalidContent_whenUpload_thenBadRequestAndNotStored() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("document", "report.pdf", "%PDF-1.4\nnot-a-pdf".getBytes(StandardCharsets.UTF_8), "application/pdf")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(400);

    verify(pdfStorageApi, never()).upload(any(), any(), any());
    assertThat(findDocuments(productId)).isEmpty();
  }

  @Test
  void givenUnsafeFileName_whenUploadAndDownload_thenNormalizedNameIsUsed() {
    when(pdfStorageApi.download(anyString(), anyString())).thenReturn(SAMPLE_PDF);
    UUID productId = createEmptyDraft(PROVIDER_1);

    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, productId, "evil.exe", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.AVAILABLE);

    assertThat(document.fileName()).isEqualTo("evil.exe.pdf");
    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id() + "/download")
        .then()
        .statusCode(200)
        .header("Content-Disposition", equalTo("attachment; filename=\"evil.exe.pdf\"; filename*=UTF-8''evil.exe.pdf"));
  }

  @Test
  void givenWrongContentType_whenUpload_thenBadRequest() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("document", "report.pdf", SAMPLE_PDF, "text/plain")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(400);
  }

  @Test
  void givenProviderDoesNotOwnProduct_whenUpload_thenNotFound() {
    UUID productId = createEmptyDraft(ADMIN);

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("document", "report.pdf", SAMPLE_PDF, "application/pdf")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(404);
  }

  @Test
  void givenDataProductAtDocumentLimit_whenUploadAnotherDocument_thenBadRequest() {
    UUID productId = createEmptyDraft(PROVIDER_1);
    // A data product accepts at most 5 documents; fill the quota, then the next upload must be rejected.
    for (int i = 0; i < 5; i++) {
      uploadDocument(PROVIDER_1, productId, "report-" + i + ".pdf", SAMPLE_PDF);
    }

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("document", "report-6.pdf", SAMPLE_PDF, "application/pdf")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(400);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenUploadedDocument_whenGetMetadataList_thenReturnsDocument(TestUserEnum user) {
    UUID productId = createEmptyDraft(user);
    DataProductDocumentMetadataDto document = uploadDocument(user, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(user)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(200)
        .body("size()", equalTo(1))
        .body("[0].id", equalTo(document.id().toString()))
        .body("[0].fileName", equalTo("report.pdf"));
  }

  @Test
  void givenNoDocuments_whenGetMetadataList_thenReturnsEmptyList() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(200)
        .body("size()", equalTo(0));
  }

  @Test
  void givenProviderDoesNotOwnProduct_whenGetMetadataList_thenNotFound() {
    UUID productId = createEmptyDraft(ADMIN);
    uploadDocument(ADMIN, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(404);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenUploadedDocument_whenGetMetadata_thenReturnsPendingScan(TestUserEnum user) {
    UUID productId = createEmptyDraft(user);
    DataProductDocumentMetadataDto document = uploadDocument(user, productId, "report.pdf", SAMPLE_PDF);

    DataProductDocumentMetadataDto metadata = AuthTestUtils.requestAs(user)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(200)
        .extract().as(DataProductDocumentMetadataDto.class);

    assertThat(metadata.id()).isEqualTo(document.id());
    assertThat(metadata.fileName()).isEqualTo("report.pdf");
    assertThat(metadata.scanStatus()).isEqualTo(DocumentScanStatusEnum.PENDING_SCAN);
  }

  @Test
  void givenAvailableDocument_whenGetMetadata_thenReturnsAvailable() {
    UUID productId = createEmptyDraft(PROVIDER_1);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, productId, "report.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.AVAILABLE);

    DataProductDocumentMetadataDto metadata = AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(200)
        .extract().as(DataProductDocumentMetadataDto.class);

    assertThat(metadata.scanStatus()).isEqualTo(DocumentScanStatusEnum.AVAILABLE);
  }

  @Test
  void givenUnknownDocument_whenGetMetadata_thenNotFound() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + UUID.randomUUID())
        .then()
        .statusCode(404);
  }

  @Test
  void givenProviderDoesNotOwnProduct_whenGetMetadata_thenNotFound() {
    UUID productId = createEmptyDraft(ADMIN);
    DataProductDocumentMetadataDto document = uploadDocument(ADMIN, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(404);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenAvailableDocument_whenDownload_thenReturnsContent(TestUserEnum user) {
    when(pdfStorageApi.download(anyString(), anyString())).thenReturn(SAMPLE_PDF);
    UUID productId = createEmptyDraft(user);
    DataProductDocumentMetadataDto document = uploadDocument(user, productId, "report.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.AVAILABLE);

    byte[] content = AuthTestUtils.requestAs(user)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id() + "/download")
        .then()
        .statusCode(200)
        .header("Content-Disposition", containsString("report.pdf"))
        .extract().asByteArray();

    assertThat(content).isEqualTo(SAMPLE_PDF);
  }

  @Test
  void givenPendingScanDocument_whenDownload_thenForbidden() {
    UUID productId = createEmptyDraft(PROVIDER_1);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id() + "/download")
        .then()
        .statusCode(403);
  }

  @Test
  void givenRejectedDocument_whenDownload_thenForbidden() {
    UUID productId = createEmptyDraft(PROVIDER_1);
    DataProductDocumentMetadataDto document = uploadDocument(PROVIDER_1, productId, "malware.pdf", SAMPLE_PDF);
    forceScanStatus(document.id(), ch.agridata.product.persistence.DocumentScanStatusEnum.REJECTED);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id() + "/download")
        .then()
        .statusCode(403);
  }

  @Test
  void givenUnknownDocument_whenDownload_thenNotFound() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + UUID.randomUUID() + "/download")
        .then()
        .statusCode(404);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenUploadedDocument_whenDelete_thenNoContentAndGone(TestUserEnum user) {
    UUID productId = createEmptyDraft(user);
    DataProductDocumentMetadataDto document = uploadDocument(user, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(user)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(204);

    AuthTestUtils.requestAs(user)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(404);
  }

  @Test
  void givenProviderDoesNotOwnProduct_whenDelete_thenNotFound() {
    UUID productId = createEmptyDraft(ADMIN);
    DataProductDocumentMetadataDto document = uploadDocument(ADMIN, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(404);
  }

  @Test
  void givenConsumer_whenDelete_thenForbidden() {
    AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + UUID.randomUUID() + "/documents/" + UUID.randomUUID())
        .then()
        .statusCode(403);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenDraftProduct_whenDeleteProduct_thenNoContentAndGone(TestUserEnum user) {
    UUID productId = createEmptyDraft(user);

    AuthTestUtils.requestAs(user)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(204);

    AuthTestUtils.requestAs(user)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(404);
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenDraftProductWithDocuments_whenDeleteProduct_thenDocumentsAndS3ObjectsDeleted(TestUserEnum user) {
    UUID productId = createEmptyDraft(user);
    DataProductDocumentMetadataDto first = uploadDocument(user, productId, "first.pdf", SAMPLE_PDF);
    DataProductDocumentMetadataDto second = uploadDocument(user, productId, "second.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(user)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(204);

    verify(pdfStorageApi).delete(anyString(), eq("data-product/" + first.id()));
    verify(pdfStorageApi).delete(anyString(), eq("data-product/" + second.id()));
    assertThat(findDocuments(productId)).isEmpty();
  }

  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenDeleteProduct_thenBadRequest(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    AuthTestUtils.requestAs(user)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("must be in state DRAFT"));

    AuthTestUtils.requestAs(user)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200);
  }

  @Test
  void givenProviderDoesNotOwnProduct_whenDeleteProduct_thenNotFound() {
    UUID productId = createEmptyDraft(ADMIN);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(404);
  }

  @Test
  void givenUnknownProduct_whenDeleteProduct_thenNotFound() {
    AuthTestUtils.requestAs(ADMIN)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + UUID.randomUUID())
        .then()
        .statusCode(404);
  }

  @Test
  void givenAlreadyDeletedProduct_whenDeleteProductAgain_thenNotFound() {
    UUID productId = createEmptyDraft(PROVIDER_1);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(204);

    AuthTestUtils.requestAs(PROVIDER_1)
        .when()
        .delete(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(404);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatch_thenReturnDto(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .restClientPathTemplate(JsonNullable.of("/test"))
        .build();

    var dataProduct = AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200)
        .extract()
        .as(DataProductDto.class);

    assertThat(dataProduct.restClient().id()).isEqualTo(UUID_B1398C9D.uuid());
    assertThat(dataProduct.name().fr()).isEqualTo(existingProduct.name().get().fr());
    assertThat(dataProduct.dataSourceSystem().id()).isEqualTo(existingProduct.dataSourceSystemId().get());
    assertThat(dataProduct.restClientPathTemplate()).isEqualTo(updateDto.restClientPathTemplate().get());
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenDraftProduct_whenPatch_thenOnlyProvidedFieldsChanged(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createDraft(user, existingProduct);

    // name and consentRequired are locked once active, but may still be changed while the product is a draft.
    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .name(JsonNullable.of(new DataProductNameDto("DE", "FR", "IT")))
        .consentRequired(JsonNullable.of(false))
        .restClientPathTemplate(JsonNullable.of("/test"))
        .build();

    var dataProduct = AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200)
        .extract()
        .as(DataProductDto.class);

    assertThat(dataProduct.stateCode()).isEqualTo(DataProductStateEnum.DRAFT);
    assertThat(dataProduct.name().de()).isEqualTo("DE");
    assertThat(dataProduct.consentRequired()).isFalse();
    assertThat(dataProduct.restClientPathTemplate()).isEqualTo("/test");
    assertThat(dataProduct.description().de()).isEqualTo(existingProduct.description().get().de());
    assertThat(dataProduct.dataSourceSystem().id()).isEqualTo(existingProduct.dataSourceSystemId().get());
    assertThat(dataProduct.restClient().id()).isEqualTo(UUID_B1398C9D.uuid());
  }

  @SneakyThrows
  @Test
  void givenActiveProductAndProvider_whenPatchNameAndDescription_thenBadRequest() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(PROVIDER_1, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .name(JsonNullable.of(new DataProductNameDto("DE", "FR", "IT")))
        .description(JsonNullable.of(new DataProductDescriptionDto("DE", "FR", "IT")))
        .restClientPathTemplate(JsonNullable.of("/test"))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("name"))
        .body("debugMessage", containsString("description"))
        .body("debugMessage", not(containsString("restClientPathTemplate")));
  }

  @SneakyThrows
  @Test
  void givenActiveProductAndProvider_whenPatchNameAndDescriptionToNull_thenBadRequest() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(PROVIDER_1, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .name(JsonNullable.of(null))
        .description(JsonNullable.of(null))
        .restClientPathTemplate(JsonNullable.of("/test"))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("name"))
        .body("debugMessage", containsString("description"))
        .body("debugMessage", not(containsString("restClientPathTemplate")));
  }

  @SneakyThrows
  @Test
  void givenActiveProductAndAdmin_whenPatchNameAndDescription_thenOk() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(ADMIN, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .name(JsonNullable.of(new DataProductNameDto("Neuer Name", "Nouveau nom", "Nuovo nome")))
        .description(JsonNullable.of(
            new DataProductDescriptionDto("Neue Beschreibung", "Nouvelle description", "Nuova descrizione")))
        .restClientPathTemplate(JsonNullable.of("/test"))
        .build();

    AuthTestUtils.requestAs(ADMIN)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatchDataSourceSystem_thenBadRequest(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .dataSourceSystemId(JsonNullable.of(UUID_4CCBfA06.uuid()))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatchDataSourceSystemToNull_thenBadRequest(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .dataSourceSystemId(JsonNullable.of(null))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("dataSourceSystemId"));
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatchConsentRequired_thenBadRequest(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .consentRequired(JsonNullable.of(false))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400);
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatchConsentRequiredToNull_thenBadRequest(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .consentRequired(JsonNullable.of(null))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("consentRequired"));
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatchPaymentRequiredToNull_thenBadRequest(TestUserEnum user) {
    // paymentRequired stays editable while active. It maps to a boolean primitive on the entity, which an
    // explicit null would unbox into a NullPointerException, so the ungrouped @NotNull has to reject it before the mapper runs.
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .paymentRequired(JsonNullable.of(null))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("paymentRequired"));
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProductWithPayment_whenPatchPricingBasisToNull_thenBadRequest(TestUserEnum user) {
    // Clearing the pricing basis while payment stays required would leave the active product violating the Submit invariant; the
    // post-patch validation has to catch it.
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);
    patchExpectingOk(user, productId, DataProductUpdateDto.builder()
        .paymentRequired(JsonNullable.of(true))
        .pricingBasis(JsonNullable.of(new DataProductDescriptionDto("<p>Gebühren pro Abruf</p>", "<p>Redevances par appel</p>",
            "<p>Tassazione per chiamata</p>")))
        .build());

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .pricingBasis(JsonNullable.of(null))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("debugMessage", containsString("pricingBasis"));
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProductWithoutPayment_whenPatchPaymentRequiredAndPricingBasis_thenReturnDto(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductDescriptionDto pricingBasis = new DataProductDescriptionDto("<p>Gebühren pro Abruf</p>", "<p>Redevances par appel</p>",
        "<p>Tassazione per chiamata</p>");
    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .paymentRequired(JsonNullable.of(true))
        .pricingBasis(JsonNullable.of(pricingBasis))
        .build();

    var resultingDataProduct = AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200)
        .extract()
        .as(DataProductDto.class);

    assertThat(resultingDataProduct.paymentRequired()).isTrue();
    assertThat(resultingDataProduct.pricingBasis().de()).isEqualTo(pricingBasis.de());
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenActiveProduct_whenPatchRestClient_thenReturnDto(TestUserEnum user) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(PROVIDER_1, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .restClientId(JsonNullable.of(UUID_5D3A4A87.uuid()))
        .build();

    var resultingDataProduct = AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200)
        .extract()
        .as(DataProductDto.class);

    assertThat(resultingDataProduct.restClient().id()).isEqualTo(UUID_5D3A4A87.uuid());
  }

  @SneakyThrows
  @Test
  void givenActiveProductAndAdmin_whenPatchOptionalFieldsToNull_thenFieldsCleared() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(ADMIN, existingProduct);
    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .restClientId(JsonNullable.of(null))
        .restClientPathTemplate(JsonNullable.of(null))
        .restClientRequestTemplate(JsonNullable.of(null))
        .restClientMethodCode(JsonNullable.of(null))
        .flowCode(JsonNullable.of(null))
        .restClientChangeDetectionPathTemplate(JsonNullable.of(null))
        .extendedDescription(JsonNullable.of(null))
        .pricingBasis(JsonNullable.of(null))
        .build();
    var dataProduct = AuthTestUtils.requestAs(ADMIN)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200)
        .extract()
        .as(DataProductDto.class);
    assertThat(dataProduct.restClient()).isNull();
    assertThat(dataProduct.restClientPathTemplate()).isNull();
    assertThat(dataProduct.restClientRequestTemplate()).isNull();
    assertThat(dataProduct.restClientMethodCode()).isNull();
    assertThat(dataProduct.flowCode()).isNull();
    assertThat(dataProduct.restClientChangeDetectionPathTemplate()).isNull();
    assertThat(dataProduct.extendedDescription()).isNull();
    assertThat(dataProduct.pricingBasis()).isNull();
  }

  @SneakyThrows
  @Test
  void givenActiveProductAndAdmin_whenPatchNameAndDescriptionToNull_thenBadRequest() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(ADMIN, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .name(JsonNullable.of(null))
        .description(JsonNullable.of(null))
        .build();

    AuthTestUtils.requestAs(ADMIN)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400)
        .body("message", equalTo("Validation failed"))
        .body("debugMessage", containsString("name"))
        .body("debugMessage", containsString("description"));
  }

  @SneakyThrows
  @ParameterizedTest
  @CsvSource({
      "PROVIDER_1, 404",
      "ADMIN, 400"
  })
  void givenActiveProductAndRestClientOfOtherProvider_whenPatchDataProduct_thenBadRequest(TestUserEnum user, int expectedStatus) {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(user, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .restClientId(JsonNullable.of(TestDataIdentifiers.RestClient.UUID_CADF12A3.uuid()))
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(expectedStatus);
  }

  @SneakyThrows
  @Test
  void givenIncompleteDraft_whenPatch_thenOkWithoutCompletenessCheck() {
    var productId = createEmptyDraft(PROVIDER_1);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .dataSourceSystemId(JsonNullable.of(UUID_5335D715.uuid()))
        .restClientId(JsonNullable.of(UUID_B1398C9D.uuid()))
        .build();

    var dataProduct = AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200)
        .extract()
        .as(DataProductDto.class);

    assertThat(dataProduct.dataSourceSystem().id()).isEqualTo(UUID_5335D715.uuid());
    assertThat(dataProduct.restClient().id()).isEqualTo(UUID_B1398C9D.uuid());
    assertThat(dataProduct.name()).isNull();
  }

  @SneakyThrows
  @ParameterizedTest
  @EnumSource(value = TestUserEnum.class, names = {"PROVIDER_1", "ADMIN"})
  void givenNonexistentProduct_whenPatch_thenNotFound(TestUserEnum user) {
    UUID nonexistentProductId = UUID.fromString("00000000-0000-0000-0000-000000000000");

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .build();

    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + nonexistentProductId)
        .then()
        .statusCode(404);
  }

  @SneakyThrows
  @Test
  void givenTooManyLinks_whenPatchDataProduct_thenBadRequest() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(PROVIDER_1, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .links(JsonNullable.of(Collections.nCopies(
            6,
            new LinkDto("https://test", "test")
        )))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400);
  }

  @SneakyThrows
  @Test
  void givenProviderDoesNotOwnProduct_whenPatch_thenNotFound() {
    UUID productId = UUID_5335D715.uuid();

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .links(JsonNullable.of(Collections.nCopies(
            3,
            new LinkDto("test", "test")
        )))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(404);
  }

  @SneakyThrows
  @Test
  void givenRestClientChangeDetectionPathTemplateTooLong_whenPatchDataProduct_thenBadRequest() {
    DataProductUpdateDto existingProduct = getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid());
    UUID productId = createActiveDataProduct(PROVIDER_1, existingProduct);

    DataProductUpdateDto updateDto = DataProductUpdateDto.builder()
        .restClientChangeDetectionPathTemplate(JsonNullable.of("a".repeat(1001)))
        .build();

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(updateDto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(400);
  }

  @Test
  void givenActiveProduct_whenUploadFile_thenSuccess() {
    UUID productId = createActiveDataProduct(PROVIDER_1, getDataProductUpdateDto(UUID_5335D715.uuid(), UUID_B1398C9D.uuid()));

    DataProductDocumentMetadataDto document = uploadDocument(ADMIN, productId, "report.pdf", SAMPLE_PDF);

    AuthTestUtils.requestAs(PROVIDER_1)
        .contentType(ContentType.JSON)
        .when()
        .get(DataProductControllerV2.PATH + "/" + productId + "/documents/" + document.id())
        .then()
        .statusCode(200);
  }

  @SneakyThrows
  private UUID createEmptyDraft(TestUserEnum user) {
    return createDraft(user, DataProductUpdateDto.builder().build());
  }

  @SneakyThrows
  private UUID createDraft(TestUserEnum user, DataProductUpdateDto dto) {
    return AuthTestUtils.requestAs(user)
        .given()
        .contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(dto))
        .when()
        .post(DataProductControllerV2.PATH)
        .then()
        .statusCode(201)
        .extract().as(DataProductDto.class)
        .id();
  }

  private UUID createActiveDataProduct(TestUserEnum user, DataProductUpdateDto dto) {
    var id = createDraft(user, dto);
    activateDataProduct(user, id);
    return id;
  }

  @SneakyThrows
  private void patchExpectingOk(TestUserEnum user, UUID productId, DataProductUpdateDto dto) {
    AuthTestUtils.requestAs(user)
        .contentType(ContentType.JSON)
        .when()
        .body(MAPPER.writeValueAsString(dto))
        .patch(DataProductControllerV2.PATH + "/" + productId)
        .then()
        .statusCode(200);
  }

  @SneakyThrows
  private Response activateDataProduct(TestUserEnum user, UUID id) {
    return AuthTestUtils.requestAs(user).given().contentType(ContentType.JSON)
        .body(MAPPER.writeValueAsString(DataProductStateEnum.ACTIVE)).when()
        .put(DataProductControllerV2.PATH + "/" + id + "/status");
  }

  private DataProductDocumentMetadataDto uploadDocument(TestUserEnum user, UUID productId, String fileName, byte[] content) {
    return AuthTestUtils.requestAs(user)
        .contentType(MediaType.MULTIPART_FORM_DATA)
        .multiPart("document", fileName, content, "application/pdf")
        .when()
        .post(DataProductControllerV2.PATH + "/" + productId + "/documents")
        .then()
        .statusCode(201)
        .extract().as(DataProductDocumentMetadataDto.class);
  }

  private void forceScanStatus(UUID documentId, ch.agridata.product.persistence.DocumentScanStatusEnum status) {
    QuarkusTransaction.requiringNew()
        .run(() -> documentRepository.update("scanStatus = ?1 where id = ?2", status, documentId));
  }

  /**
   * Archived documents are hidden by {@code @SQLRestriction}, so an empty result means they were soft-deleted.
   */
  private List<DataProductDocumentEntity> findDocuments(UUID productId) {
    return QuarkusTransaction.requiringNew().call(() -> documentRepository.findByDataProductId(productId));
  }
}

