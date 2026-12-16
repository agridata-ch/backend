package ch.agridata.datatransferv2.service.utils;

import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.product.dto.DataProductProviderConfigurationDto;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class RestClientTemplateParserTest {

  @Test
  void givenPathAndBodyTemplate_whenPlaceholderNames_thenNamesOfBothAreReturned() {
    var configuration = createConfiguration("/path/{{bur}}?dataPackage=X&dateFrom={{ dateFrom }}", "{\"year\": \"{{year}}\"}");

    assertThat(RestClientTemplateParser.placeholderNames(configuration)).containsExactlyInAnyOrder("bur", "dateFrom", "year");
  }

  @Test
  void givenTemplatesWithoutPlaceholders_whenPlaceholderNames_thenEmptySetIsReturned() {
    assertThat(RestClientTemplateParser.placeholderNames(createConfiguration("/path", null))).isEmpty();
  }

  private DataProductProviderConfigurationDto createConfiguration(String pathTemplate, String requestTemplate) {
    return DataProductProviderConfigurationDto.builder()
        .id(UUID.randomUUID())
        .restClientPathTemplate(pathTemplate)
        .restClientRequestTemplate(requestTemplate)
        .build();
  }
}
