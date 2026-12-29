package ch.agridata.common.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ch.agridata.common.exceptions.InvalidStateException;
import io.quarkus.security.identity.SecurityIdentity;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class AgridataSecurityIdentityTest {

  private final JsonWebToken jwt = mock(JsonWebToken.class);
  private final SecurityIdentity securityIdentity = mock(SecurityIdentity.class);
  private final AgridataSecurityIdentity identity = new AgridataSecurityIdentity(securityIdentity);

  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"", " "})
  void givenMissingOrBlankMobileNumber_whenGetMobileNumberOrElseThrow_thenThrowInvalidStateException(String mobileNumber) {
    givenMobileNumber(mobileNumber);

    assertThatThrownBy(identity::getMobileNumberOrElseThrow)
        .isInstanceOf(InvalidStateException.class)
        .hasMessageContaining("no mobile number");
  }

  @Test
  void givenMobileNumber_whenGetMobileNumberOrElseThrow_thenReturnIt() {
    givenMobileNumber("+41790000000");

    assertThat(identity.getMobileNumberOrElseThrow()).isEqualTo("+41790000000");
  }

  private void givenMobileNumber(String mobileNumber) {
    when(securityIdentity.getPrincipal()).thenReturn(jwt);
    when(jwt.getClaim("mobile_number")).thenReturn(mobileNumber);
  }
}
