package integration.common.exceptions;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.Mockito.when;

import ch.agridata.user.controller.AgbRevisionController;
import ch.agridata.user.service.AgbRevisionService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Verifies that exceptions which are also thrown by the JDK and libraries are treated as internal errors and not as client errors.
 *
 * @CommentLastReviewed 2026-12-28
 */
@QuarkusTest
class JavaExceptionTest {

  @InjectMock
  AgbRevisionService agbRevisionService;

  static Stream<RuntimeException> javaExceptions() {
    return Stream.of(new IllegalArgumentException("internal"), new IllegalStateException("internal"));
  }

  @ParameterizedTest
  @MethodSource("javaExceptions")
  void givenJavaException_whenCallEndpoint_thenInternalServerError(RuntimeException exception) {
    when(agbRevisionService.getCurrentRevision()).thenThrow(exception);

    RestAssured.when().get("/" + AgbRevisionController.PATH + "/current-agb-revision")
        .then()
        .statusCode(500)
        .body("message", equalTo("An error occurred"));
  }
}
