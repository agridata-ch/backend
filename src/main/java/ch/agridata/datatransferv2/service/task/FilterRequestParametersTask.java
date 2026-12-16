package ch.agridata.datatransferv2.service.task;

import ch.agridata.datatransferv2.service.AgridataContext;
import ch.agridata.datatransferv2.service.utils.RestClientTemplateParser;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Removes request parameters that must not influence the data transfer, so that the consent check and the provider request
 * see the same parameters. Removed (case-insensitive) are parameters colliding with a query parameter fixed in the path
 * template or with a placeholder name, which the provider would otherwise receive twice, and date parameters the templates
 * do not bind as placeholder, which would otherwise shift the period of the consent check. Placeholder names matched
 * exactly are always kept. Parameters are ignored instead of rejected so that existing consumers sending them keep working.
 *
 * @CommentLastReviewed 2026-12-16
 */
@ApplicationScoped
@RequiredArgsConstructor
@Slf4j
public class FilterRequestParametersTask implements UnaryOperator<AgridataContext> {

  private static final Set<String> DATE_PARAMETERS = Set.of("date", "datefrom", "dateto", "datetimefrom", "datetimeto");

  @Override
  public AgridataContext apply(final AgridataContext context) {
    var configuration = context.getProductProviderConfiguration();
    var placeholderNames = RestClientTemplateParser.placeholderNames(configuration);
    var templateQueryParamNames = queryParamNames(configuration.restClientPathTemplate());

    var ignored = context.getRequestParameters().keySet().stream()
        .filter(key -> !placeholderNames.contains(key))
        .filter(key -> {
          var name = key.toLowerCase(Locale.ROOT);
          return templateQueryParamNames.contains(name) || DATE_PARAMETERS.contains(name)
              || placeholderNames.stream().anyMatch(key::equalsIgnoreCase);
        })
        .collect(Collectors.toSet());

    if (!ignored.isEmpty()) {
      log.info("Ignoring request parameters {} for productId={}", ignored, context.getProductId());
      var remaining = new HashMap<>(context.getRequestParameters());
      remaining.keySet().removeAll(ignored);
      context.setRequestParameters(remaining);
    }

    return context;
  }

  private static Set<String> queryParamNames(final String pathTemplate) {
    if (pathTemplate == null || !pathTemplate.contains("?")) {
      return Set.of();
    }
    return Arrays.stream(pathTemplate.substring(pathTemplate.indexOf('?') + 1).split("&"))
        .map(pair -> pair.split("=", 2)[0].strip().toLowerCase(Locale.ROOT))
        .collect(Collectors.toSet());
  }
}
