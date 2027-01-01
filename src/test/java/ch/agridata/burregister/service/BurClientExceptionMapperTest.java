package ch.agridata.burregister.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ch.agridata.common.exceptions.ExternalWebServiceException;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

class BurClientExceptionMapperTest {

  private final Response response = mock(Response.class);

  @Test
  void givenErrorResponse_whenToThrowable_thenMessageContainsStatusButNoBody() {
    when(response.getStatus()).thenReturn(500);
    when(response.readEntity(String.class)).thenReturn("upstream-secret");

    assertThat(new BurClientExceptionMapper().toThrowable(response))
        .isInstanceOf(ExternalWebServiceException.class)
        .hasMessage("BUR service error: HTTP 500");
  }

  @Test
  void givenUnreadableBody_whenToThrowable_thenStatusIsStillReported() {
    when(response.getStatus()).thenReturn(500);
    when(response.readEntity(String.class)).thenThrow(new ProcessingException("connection reset"));

    assertThat(new BurClientExceptionMapper().toThrowable(response))
        .isInstanceOf(ExternalWebServiceException.class)
        .hasMessage("BUR service error: HTTP 500");
  }
}
