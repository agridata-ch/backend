package ch.agridata.tvd.service;

import ch.agridata.common.exceptions.ExternalWebServiceException;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

/**
 * Maps non-successful TVD REST client responses to a runtime exception. Attempts to read the response body for
 * diagnostic details and wraps the HTTP status and payload in an {@link ExternalWebServiceException}. HTTP 404 is mapped to the more
 * specific {@link TvdNotFoundException}.
 *
 * @CommentLastReviewed 2026-12-02
 */
@Slf4j
public class TvdClientExceptionMapper implements ResponseExceptionMapper<RuntimeException> {

  @Override
  public RuntimeException toThrowable(Response response) {
    String body = "<no response body>";
    try {
      body = response.readEntity(String.class);
    } catch (Exception e) {
      log.warn("Failed to read error response body", e);
    }

    var message = "TVD service error: HTTP " + response.getStatus() + " – " + body;
    if (response.getStatus() == Response.Status.NOT_FOUND.getStatusCode()) {
      return new TvdNotFoundException(message);
    }
    return new ExternalWebServiceException(message);
  }
}
