package ch.agridata.agreement.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * Lists how opening a consent request changed it.
 *
 * @CommentLastReviewed 2026-12-09
 */

@Schema(
    description = """
        How opening changed the consent request:
        - CREATED: The consent request did not exist and has been created
        - REOPENED: The consent request was withdrawn and has been reopened
        - EXISTING: The consent request already existed and was neither created nor reopened
        """
)
public enum ConsentRequestChangeEnum {
  CREATED,
  REOPENED,
  EXISTING
}
