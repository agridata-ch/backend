package ch.agridata.bit.service;

import ch.agridata.common.exceptions.ExternalWebServiceException;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

/**
 * Maps non-successful BIT evidence Signing API responses to a runtime exception.
 * The response body is only logged, the {@link ExternalWebServiceException} carries just the HTTP status
 * so that no upstream details reach API clients.
 *
 * @CommentLastReviewed 2026-12-28
 */
@Slf4j
public class BitClientExceptionMapper implements ResponseExceptionMapper<RuntimeException> {

  @Override
  public RuntimeException toThrowable(Response response) {
    String body = "<no response body>";
    try {
      body = response.readEntity(String.class);
    } catch (Exception e) {
      log.warn("Failed to read BIT error response body", e);
    }
    log.warn("BIT error response: status={} body={}", response.getStatus(), body);
    return new ExternalWebServiceException("BIT Signing service error: HTTP " + response.getStatus());
  }
}
