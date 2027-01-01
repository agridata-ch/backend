package ch.agridata.common.exceptions;

/**
 * Indicates a fault on our side that the client cannot influence, e.g. a missing resource or configuration or a failed PDF generation.
 * It therefore results in a 500 response, whose message is not returned to the client in production.
 *
 * @CommentLastReviewed 2026-12-28
 */
public class TechnicalException extends RuntimeException {

  public TechnicalException(String message) {
    super(message);
  }

  public TechnicalException(String message, Throwable cause) {
    super(message, cause);
  }

}
