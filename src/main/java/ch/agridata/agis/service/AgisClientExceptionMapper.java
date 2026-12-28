package ch.agridata.agis.service;

import ch.agridata.common.exceptions.ExternalWebServiceException;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

/**
 * Maps error responses from the AGIS API into application-specific exceptions. The response body is only logged, the
 * exception carries just the HTTP status so that no upstream details reach API clients.
 *
 * @CommentLastReviewed 2026-12-28
 */
@Slf4j
public class AgisClientExceptionMapper implements ResponseExceptionMapper<RuntimeException> {

  @Override
  public RuntimeException toThrowable(Response response) {
    String body = "<no response body>";
    try {
      body = response.readEntity(String.class);
    } catch (Exception e) {
      log.warn("Failed to read error response body", e);
    }

    log.warn("AGIS error response: status={} body={}", response.getStatus(), body);
    return new ExternalWebServiceException("AGIS service error: HTTP " + response.getStatus());
  }
}
