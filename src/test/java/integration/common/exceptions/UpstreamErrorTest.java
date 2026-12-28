package integration.common.exceptions;

import static com.github.tomakehurst.wiremock.client.WireMock.any;
import static com.github.tomakehurst.wiremock.client.WireMock.serverError;
import static com.github.tomakehurst.wiremock.client.WireMock.urlMatching;
import static integration.testutils.AuthTestUtils.requestAs;
import static integration.testutils.TestUserEnum.ADMIN;
import static integration.testutils.TestUserEnum.PRODUCER_AGIS_TVD_UNAVAILABLE;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agis.service.AgisClientExceptionMapper;
import ch.agridata.burregister.controller.BurRegisterController;
import ch.agridata.burregister.service.BurClientExceptionMapper;
import ch.agridata.tvd.service.TvdClientExceptionMapper;
import ch.agridata.user.controller.UserController;
import com.github.tomakehurst.wiremock.client.WireMock;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.test.junit.QuarkusTest;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jboss.logmanager.ExtHandler;
import org.jboss.logmanager.ExtLogRecord;
import org.jboss.logmanager.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Verifies that error bodies of the federal registers are only written to the server log, where they can be found by the requestId, and are
 * never part of the response (even though return-debug is enabled in tests).
 *
 * @CommentLastReviewed 2026-12-28
 */
@QuarkusTest
@ConnectWireMock
class UpstreamErrorTest {

  private static final String UPSTREAM_BODY = "upstream-secret";
  private static final List<Logger> LOGGERS = List.of(
      Logger.getLogger(AgisClientExceptionMapper.class.getName()),
      Logger.getLogger(TvdClientExceptionMapper.class.getName()),
      Logger.getLogger(BurClientExceptionMapper.class.getName()));

  private final CapturingHandler logHandler = new CapturingHandler();

  WireMock wireMock;

  @BeforeEach
  void setUp() {
    wireMock.resetToDefaultMappings();
    wireMock.register(any(urlMatching("/(agis|tvd|bur-register)/.*")).atPriority(1).willReturn(serverError().withBody(UPSTREAM_BODY)));
    LOGGERS.forEach(logger -> logger.addHandler(logHandler));
  }

  @AfterEach
  void tearDown() {
    LOGGERS.forEach(logger -> logger.removeHandler(logHandler));
    wireMock.resetToDefaultMappings();
  }

  @Test
  void givenBurError_whenGetByUid_thenBodyIsOnlyLogged() {
    var response = requestAs(ADMIN).when()
        .get(BurRegisterController.PATH + "/search/CHE999999999")
        .then().statusCode(502).extract();

    assertThat(response.asString()).contains("BUR service error: HTTP 500").doesNotContain(UPSTREAM_BODY);
    assertBodyLogged(BurClientExceptionMapper.class, response.path("requestId"));
  }

  @Test
  void givenAgisAndTvdError_whenGetAuthorizedUids_thenBodiesAreOnlyLogged() {
    var response = requestAs(PRODUCER_AGIS_TVD_UNAVAILABLE).when()
        .get(UserController.PATH + "/authorized-uids")
        .then().statusCode(504).extract();

    assertThat(response.asString()).doesNotContain(UPSTREAM_BODY);
    assertBodyLogged(AgisClientExceptionMapper.class, response.path("requestId"));
    assertBodyLogged(TvdClientExceptionMapper.class, response.path("requestId"));
  }

  private void assertBodyLogged(Class<?> logger, String requestId) {
    assertThat(requestId).isNotBlank();
    assertThat(logHandler.entries).anySatisfy(entry -> {
      assertThat(entry.logger()).isEqualTo(logger.getName());
      assertThat(entry.requestId()).isEqualTo(requestId);
      assertThat(entry.message()).contains(UPSTREAM_BODY);
    });
  }

  private record LogEntry(String logger, String requestId, String message) {
  }

  /**
   * Reads the requestId while the record is published, because the MDC is only available on the logging thread.
   */
  private static class CapturingHandler extends ExtHandler {

    private final Queue<LogEntry> entries = new ConcurrentLinkedQueue<>();

    @Override
    protected void doPublish(ExtLogRecord logRecord) {
      entries.add(new LogEntry(logRecord.getLoggerName(), logRecord.getMdc("requestId"), logRecord.getFormattedMessage()));
    }
  }
}
