package ch.agridata.tvd.service;

import ch.agridata.common.exceptions.ExternalWebServiceException;

/**
 * Signals that the TVD API answered with HTTP 404, e.g. because a legal unit does not exist. Retrying such a call is pointless. It is an
 * {@link ExternalWebServiceException}, so callers that do not care about the difference treat it like any other failed TVD call.
 *
 * @CommentLastReviewed 2026-12-02
 */
public class TvdNotFoundException extends ExternalWebServiceException {

  public TvdNotFoundException(String message) {
    super(message);
  }
}
