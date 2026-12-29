package ch.agridata.common.exceptions;

/**
 * Indicates that a request is valid, but not possible in the current state, e.g. editing a data request that is no longer a draft.
 * It therefore results in a 409 response, whose message is returned to the client. Unlike {@link IllegalStateException}, it is never
 * thrown by the JDK or a library.
 *
 * @CommentLastReviewed 2026-12-28
 */
public class InvalidStateException extends RuntimeException {

  public InvalidStateException(String message) {
    super(message);
  }
}
