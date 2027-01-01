package ch.agridata.common.exceptions;

/**
 * Indicates that a data request draft was not created because the consumer already has the maximum number of drafts.
 *
 * @CommentLastReviewed 2026-12-30
 */
public class DraftLimitExceededException extends RuntimeException {

  public DraftLimitExceededException(int maxDrafts) {
    super("Cannot create new data request: maximum number of " + maxDrafts + " draft requests reached");
  }
}
