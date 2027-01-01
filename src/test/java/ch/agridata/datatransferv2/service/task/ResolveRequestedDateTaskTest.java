package ch.agridata.datatransferv2.service.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import ch.agridata.datatransferv2.service.AgridataContext;
import ch.agridata.datatransferv2.service.FlowEnum;
import com.google.common.collect.Range;
import jakarta.validation.ValidationException;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

class ResolveRequestedDateTaskTest {

  private ResolveRequestedDateTask task;

  @BeforeEach
  void setUp() {
    task = new ResolveRequestedDateTask();
  }

  @ParameterizedTest(name = "[{0}]")
  @MethodSource("requestParamCases")
  void givenRequestParams_whenApply_thenRequestedDateRangeIsResolved(
      @SuppressWarnings("unused") String description,
      Map<String, String> params,
      Range<@NotNull LocalDate> expectedRange) {
    var context = createContextWithParams(params);

    assertThat(task.apply(context).getRequestedDateRange()).isEqualTo(expectedRange);
  }

  static Stream<Arguments> requestParamCases() {
    return Stream.of(
        Arguments.of("date only → single-day range",
            Map.of("date", "2026-01-15"),
            Range.closed(LocalDate.of(2026, 1, 15), LocalDate.of(2026, 1, 15))),
        Arguments.of("dateFrom only → from to today",
            Map.of("dateFrom", "2025-06-01"),
            Range.closed(LocalDate.of(2025, 6, 1), LocalDate.now())),
        Arguments.of("dateFrom and dateTo → explicit range",
            Map.of("dateFrom", "2025-12-01", "dateTo", "2026-01-15"),
            Range.closed(LocalDate.of(2025, 12, 1), LocalDate.of(2026, 1, 15))),
        Arguments.of("date, dateFrom and dateTo → widest span",
            Map.of("date", "2026-03-01", "dateFrom", "2025-12-01", "dateTo", "2026-06-01"),
            Range.closed(LocalDate.of(2025, 12, 1), LocalDate.of(2026, 6, 1))),
        Arguments.of("dateTimeFrom and dateTimeTo → span from their dates",
            Map.of("dateTimeFrom", "2025-06-01T08:30:00", "dateTimeTo", "2026-01-15T22:00:00"),
            Range.closed(LocalDate.of(2025, 6, 1), LocalDate.of(2026, 1, 15))),
        Arguments.of("dateTime with fractional seconds → span from their dates",
            Map.of("dateTimeFrom", "2025-06-01T00:30:00.123", "dateTimeTo", "2026-01-15T23:00:00.999"),
            Range.closed(LocalDate.of(2025, 6, 1), LocalDate.of(2026, 1, 15))),
        Arguments.of("mixed date, dateTo and dateTimeFrom → widest span",
            Map.of("date", "2026-01-01", "dateTo", "2026-03-01", "dateTimeFrom", "2025-01-01T10:00:00"),
            Range.closed(LocalDate.of(2025, 1, 1), LocalDate.of(2026, 3, 1))),
        Arguments.of("no params → today to today",
            Map.of(),
            Range.closed(LocalDate.now(), LocalDate.now())));
  }

  @Test
  void givenDateFromAfterDateTo_whenApply_thenValidationExceptionIsThrown() {
    var context = createContextWithParams(Map.of("dateFrom", "2026-03-09", "dateTo", "2026-03-01"));

    assertThatThrownBy(() -> task.apply(context))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("Invalid date range");
  }

  @ParameterizedTest
  @CsvSource({"date,2026-13-01", "dateTo,01.03.2026", "dateTimeFrom,2026-03-01"})
  void givenMalformedDate_whenApply_thenValidationExceptionNamesParameter(String parameter, String value) {
    var context = createContextWithParams(Map.of(parameter, value));

    assertThatThrownBy(() -> task.apply(context))
        .isInstanceOf(ValidationException.class)
        .hasMessage("Invalid value for parameter '" + parameter + "': " + value);
  }

  private AgridataContext createContextWithParams(Map<String, String> params) {
    return AgridataContext.builder()
        .productId(UUID.randomUUID())
        .flowEnum(FlowEnum.BUR_BASED_POST_VALIDATION)
        .requestParameters(params)
        .build();
  }
}
