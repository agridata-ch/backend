package ch.agridata.common.dto;

/**
 * Lists generic exception categories across the system. It standardizes error reporting for internal and client-facing responses.
 *
 * @CommentLastReviewed 2026-12-30
 */
public enum ExceptionEnum {
  GENERIC,
  UID_MISSING,
  UID_CLAIM_MISSING,
  EXTERNAL_SERVICE_ERROR,
  CONSENT_NOT_GRANTED,
  OTP_INVALID,
  OTP_LOCKED,
  OTP_EXPIRED,
  OTP_RESEND_COOLDOWN,
  DATA_PROVIDER_ERROR,
  DRAFT_LIMIT_EXCEEDED,
  EXPORT_LIMIT_EXCEEDED,
  EXPORT_CAPACITY_EXHAUSTED,
  LOGO_PROCESSING_CAPACITY_EXHAUSTED,
  AGB_VERSION_ALREADY_EXISTS,
  AGB_VERSION_NOT_NEWER,
  CONTRACT_TEMPLATE_OUTDATED,
  MAINTENANCE // Used by the AWS load balancer to indicate that the service is temporarily unavailable due to maintenance
}
