package ch.agridata.datatransferv2.service.utils;

import ch.agridata.product.dto.DataProductProviderConfigurationDto;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Shared helpers for the placeholder syntax {@code {{name}}} in the rest client templates (path and body) of a data product.
 *
 * @CommentLastReviewed 2026-12-16
 */
public final class RestClientTemplateParser {

  public static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{\\s*([a-zA-Z0-9_\\-.]+)\\s*}}");

  private RestClientTemplateParser() {
  }

  /**
   * Returns the names of all placeholders in the path and body template of the given configuration.
   */
  public static Set<String> placeholderNames(final DataProductProviderConfigurationDto configuration) {
    return Stream.of(configuration.restClientPathTemplate(), configuration.restClientRequestTemplate())
        .filter(Objects::nonNull)
        .flatMap(template -> PLACEHOLDER_PATTERN.matcher(template).results())
        .map(match -> match.group(1))
        .collect(Collectors.toSet());
  }
}
