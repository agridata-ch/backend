package ch.agridata.common.security;

import static ch.agridata.common.utils.AuthenticationUtil.CONSUMER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.SUPPORT_ROLE;

import ch.agridata.common.exceptions.InvalidStateException;
import ch.agridata.common.exceptions.UidClaimMissingException;
import com.fasterxml.uuid.Generators;
import io.quarkus.oidc.UserInfo;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.ForbiddenException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.eclipse.microprofile.jwt.JsonWebToken;

/**
 * Provides access to user-related security claims. It extracts identifiers, email, and UID from security tokens and ensures validity.
 *
 * @CommentLastReviewed 2026-09-16
 */

@RequestScoped
@RequiredArgsConstructor
public class AgridataSecurityIdentity {

  public static final String ACCESS_TOKEN_CLAIM_AGATE_LOGIN_ID = "loginid";
  public static final UUID AGRIDATA_AGATE_LOGIN_NAMESPACE =
      UUID.nameUUIDFromBytes("agridata-agate-login-id".getBytes(StandardCharsets.UTF_8));
  private static final String ACCESS_TOKEN_CLAIM_UID = "uid";
  private static final String ACCESS_TOKEN_CLAIM_KT_ID_P = "KT_ID_P";
  private static final String ACCESS_TOKEN_CLAIM_PHONE_NUMBER = "phone_number";
  private static final String ACCESS_TOKEN_CLAIM_MOBILE_NUMBER = "mobile_number";

  private final SecurityIdentity securityIdentity;

  @Setter
  private String impersonatedAgateLoginId;
  @Setter
  private String impersonatedKtIdP;
  /**
   * Optional user ID that can be set by scheduled or async jobs to provide a
   * dedicated identity for auditing and traceability when no regular user
   * context is available.
   */
  @Setter
  private UUID runAsUserId;

  public UUID getUserId() {
    if (runAsUserId != null) {
      return runAsUserId;
    }
    String agateLoginId = getAgateLoginId();
    if (agateLoginId == null) {
      throw new ForbiddenException("No agateLoginId found");
    }
    return Generators.nameBasedGenerator(AGRIDATA_AGATE_LOGIN_NAMESPACE).generate(agateLoginId);
  }

  /**
   * Returns the Agate login ID of the currently authenticated user.
   *
   * <p>This method never returns an impersonated value. If support-user impersonation is enabled
   * and the current operation should run in the context of the impersonated user, use
   * {@link #getAgateLoginIdOrImpersonatedAgateLoginId()} instead.
   *
   * @return the Agate login ID of the authenticated user (from the access token claim)
   */
  public String getAgateLoginId() {
    return extractClaim(securityIdentity, ACCESS_TOKEN_CLAIM_AGATE_LOGIN_ID);
  }

  /**
   * Returns the Agate login ID for the effective user context.
   *
   * <p>By default, this is the Agate login ID of the authenticated user. If a support user is currently
   * impersonating another user, this method returns the Agate login ID of the impersonated user.
   *
   * <p>If you always need the Agate login ID of the authenticated user (ignoring impersonation), use
   * {@link #getAgateLoginId()}.
   *
   * @return the Agate login ID of the authenticated user, or of the impersonated user if impersonation is active
   */
  public String getAgateLoginIdOrImpersonatedAgateLoginId() {
    return isImpersonating() ? impersonatedAgateLoginId : getAgateLoginId();
  }

  /**
   * Returns the KT_ID_P of the currently authenticated user.
   *
   * <p>This method never returns an impersonated value. If support-user impersonation is enabled and the
   * current operation should run in the context of the impersonated user, use
   * {@link #getKtIdpOrImpersonatedKtIdP()} instead.
   *
   * @return the KT_ID_P of the authenticated user (from the access token claim)
   */
  public String getKtIdP() {
    return extractClaim(securityIdentity, ACCESS_TOKEN_CLAIM_KT_ID_P);
  }

  /**
   * Returns the KT_ID_P for the effective user context.
   *
   * <p>By default, this is the KT_ID_P of the authenticated user. If a support user is currently
   * impersonating another user, this method returns the KT_ID_P of the impersonated user.
   *
   * <p>If you always need the KT_ID_P of the authenticated user (ignoring impersonation), use
   * {@link #getKtIdP()}.
   *
   * @return the KT_ID_P of the authenticated user, or of the impersonated user if impersonation is active
   */
  public String getKtIdpOrImpersonatedKtIdP() {
    return isImpersonating() ? impersonatedKtIdP : getKtIdP();
  }

  public String getUidOrElseThrow() {
    return getUid().orElseThrow(() -> new UidClaimMissingException("User with agateLoginId " + getAgateLoginId() + " has no UID assigned"));
  }

  public Optional<String> getUid() {
    return Optional.ofNullable(extractClaim(securityIdentity, ACCESS_TOKEN_CLAIM_UID));
  }

  public String getMobileNumberOrElseThrow() {
    return getMobileNumber().filter(StringUtils::isNotBlank).orElseThrow(
        () -> new InvalidStateException("User with agateLoginId " + getAgateLoginId() + " has no mobile number assigned"));
  }

  public Optional<String> getMobileNumber() {
    return Optional.ofNullable(extractClaim(securityIdentity, ACCESS_TOKEN_CLAIM_MOBILE_NUMBER));
  }

  public UserInfo getUserInfoOrElseThrow() {
    return getUserInfo().orElseThrow(
        () -> new ForbiddenException("UserInfo of user with agateLoginId " + getAgateLoginId() + " not found"));
  }

  /**
   * Returns the UserInfo of the authenticated user. Empty for service accounts, see {@link ServiceAccountTenantConfigResolver}.
   */
  public Optional<UserInfo> getUserInfo() {
    return Optional.ofNullable(securityIdentity.getAttribute("userinfo"));
  }

  public boolean isAnonymous() {
    return securityIdentity.isAnonymous();
  }

  public boolean isImpersonating() {
    return impersonatedAgateLoginId != null;
  }

  public boolean isSupport() {
    return securityIdentity.hasRole(SUPPORT_ROLE);
  }

  public boolean isConsumer() {
    return securityIdentity.hasRole(CONSUMER_ROLE);
  }

  public Set<String> getRoles() {
    return securityIdentity.getRoles();
  }

  private String extractClaim(SecurityIdentity securityIdentity, String claimName) {
    var principal = securityIdentity.getPrincipal();
    if (principal instanceof JsonWebToken jwt) {
      return jwt.getClaim(claimName);
    } else {
      return null;
    }
  }

}
