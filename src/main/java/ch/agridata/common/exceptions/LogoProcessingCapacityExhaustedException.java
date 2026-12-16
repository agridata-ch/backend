package ch.agridata.common.exceptions;

import lombok.Getter;

/**
 * Indicates that a logo upload was rejected because the maximum number of concurrently processed logos is reached. Carries the
 * number of seconds after which the client may retry.
 *
 * @CommentLastReviewed 2026-12-15
 */
@Getter
public class LogoProcessingCapacityExhaustedException extends RuntimeException {

  private final int retryAfterSeconds;

  public LogoProcessingCapacityExhaustedException(int retryAfterSeconds) {
    super("Maximum number of concurrent logo uploads is reached. Please retry in " + retryAfterSeconds + " seconds.");
    this.retryAfterSeconds = retryAfterSeconds;
  }
}
