package ch.agridata.datatransferv2.service.task;

import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.datatransferv2.service.AgridataContext;
import ch.agridata.datatransferv2.service.FlowEnum;
import ch.agridata.product.dto.DataProductProviderConfigurationDto;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FilterRequestParametersTaskTest {

  private static final String BUR = "A12345678";
  private static final String RECIPIENT_UID = "CHE123456789";
  private static final String LIVESTOCK_TEMPLATE = "v1.0/animal/shared-data/cattle/livestock?dataPackage=TVD_CattleLivestockV1"
      + "&localUnitNumber={{bur}}&dateFrom={{dateFrom}}&dateTo={{dateTo}}&recipientUid={{recipientUid}}";
  private static final String FARM_DATA_TEMPLATE = "api-zo/v1.0/shared-data/localunits/{{bur}}?dataPackage=ZOAPI_FarmDataV1"
      + "&recipientUid={{recipientUid}}";

  private FilterRequestParametersTask task;

  @BeforeEach
  void setUp() {
    task = new FilterRequestParametersTask();
  }

  @Test
  void givenOnlyPlaceholderAndUnrelatedParameters_whenApply_thenAllParametersAreKept() {
    var params = Map.of("bur", BUR, "dateFrom", "2026-01-01", "dateTo", "2026-02-01", "recipientUid", RECIPIENT_UID,
        "expand", "parentage");
    var context = createContext(LIVESTOCK_TEMPLATE, params);

    var result = task.apply(context);

    assertThat(result.getRequestParameters()).isEqualTo(params);
  }

  @ParameterizedTest
  @ValueSource(strings = {"dataPackage", "localUnitNumber", "DateFrom", "RECIPIENTUID"})
  void givenParameterCollidingWithTemplateQueryParameter_whenApply_thenParameterIsRemoved(String key) {
    var context = createContext(LIVESTOCK_TEMPLATE, Map.of(
        "bur", BUR, "dateFrom", "2026-01-01", "dateTo", "2026-02-01", "recipientUid", RECIPIENT_UID, key, "X"));

    var result = task.apply(context);

    assertThat(result.getRequestParameters()).containsOnlyKeys("bur", "dateFrom", "dateTo", "recipientUid");
  }

  @ParameterizedTest
  @ValueSource(strings = {"date", "dateFrom", "dateTo", "DateFrom", "dateTimeFrom", "dateTimeTo"})
  void givenDateParameterNotBoundByTemplate_whenApply_thenParameterIsRemoved(String key) {
    var context = createContext(FARM_DATA_TEMPLATE, Map.of("bur", BUR, "recipientUid", RECIPIENT_UID, key, "2010-01-01"));

    var result = task.apply(context);

    assertThat(result.getRequestParameters()).containsOnlyKeys("bur", "recipientUid");
  }

  @ParameterizedTest
  @ValueSource(strings = {"BUR", "Bur"})
  void givenCaseVariantOfPathPlaceholderName_whenApply_thenParameterIsRemoved(String key) {
    var context = createContext(FARM_DATA_TEMPLATE, Map.of("bur", BUR, "recipientUid", RECIPIENT_UID, key, "X"));

    var result = task.apply(context);

    assertThat(result.getRequestParameters()).containsOnlyKeys("bur", "recipientUid");
  }

  @Test
  void givenWhitespaceAroundTemplateQueryParameterName_whenApply_thenCollidingParameterIsRemoved() {
    var context = createContext("/livestock?recipientUid={{recipientUid}}& dataPackage =X",
        Map.of("recipientUid", RECIPIENT_UID, "dataPackage", "Y"));

    var result = task.apply(context);

    assertThat(result.getRequestParameters()).containsOnlyKeys("recipientUid");
  }

  private AgridataContext createContext(String pathTemplate, Map<String, String> params) {
    return AgridataContext.builder()
        .productId(UUID.randomUUID())
        .flowEnum(FlowEnum.BUR_BASED_POST_VALIDATION)
        .productProviderConfiguration(DataProductProviderConfigurationDto.builder()
            .id(UUID.randomUUID())
            .restClientPathTemplate(pathTemplate)
            .build())
        .requestParameters(params)
        .build();
  }
}
