package ch.agridata.datatransferv2.service.task;

import ch.agridata.datatransferv2.service.AgridataContext;
import com.google.common.collect.Range;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ValidationException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Extracts the requested date from the request parameters and sets it on the context.
 *
 * @CommentLastReviewed 2026-08-24
 */
@ApplicationScoped
@RequiredArgsConstructor
@Slf4j
public class ResolveRequestedDateTask implements UnaryOperator<AgridataContext> {

  @Override
  public AgridataContext apply(final AgridataContext context) {
    var params = context.getRequestParameters();

    var lower = Stream.of(date(params, "date"), date(params, "dateFrom"), dateTime(params, "dateTimeFrom"))
        .flatMap(Optional::stream)
        .min(Comparator.naturalOrder())
        .orElseGet(LocalDate::now);
    var upper = Stream.of(date(params, "date"), date(params, "dateTo"), dateTime(params, "dateTimeTo"))
        .flatMap(Optional::stream)
        .max(Comparator.naturalOrder())
        .orElseGet(LocalDate::now);

    if (lower.isAfter(upper)) {
      throw new ValidationException("Invalid date range: " + lower + " is after " + upper);
    }
    var requestedDateRange = Range.closed(lower, upper);
    context.setRequestedDateRange(requestedDateRange);

    log.debug("Resolved requestedDateRange from request: {}", requestedDateRange);

    return context;
  }

  private static Optional<LocalDate> date(final Map<String, String> params, final String key) {
    return parse(params, key, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  private static Optional<LocalDate> dateTime(final Map<String, String> params, final String key) {
    return parse(params, key, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
  }

  private static Optional<LocalDate> parse(final Map<String, String> params, final String key, final DateTimeFormatter formatter) {
    try {
      return Optional.ofNullable(params.get(key)).map(value -> LocalDate.from(formatter.parse(value)));
    } catch (DateTimeParseException e) {
      throw new ValidationException("Invalid value for parameter '" + key + "': " + params.get(key), e);
    }
  }
}
