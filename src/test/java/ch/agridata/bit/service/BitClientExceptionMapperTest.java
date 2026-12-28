package ch.agridata.bit.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ch.agridata.common.exceptions.ExternalWebServiceException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

class BitClientExceptionMapperTest {

  @Test
  void givenErrorResponse_whenToThrowable_thenMessageContainsStatusButNoBody() {
    var response = mock(Response.class);
    when(response.getStatus()).thenReturn(500);
    when(response.readEntity(String.class)).thenReturn("upstream-secret");

    assertThat(new BitClientExceptionMapper().toThrowable(response))
        .isInstanceOf(ExternalWebServiceException.class)
        .hasMessage("BIT Signing service error: HTTP 500");
  }
}
