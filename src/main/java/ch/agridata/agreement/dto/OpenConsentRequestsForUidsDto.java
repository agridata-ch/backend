package ch.agridata.agreement.dto;

import ch.agridata.common.validation.UidValidation;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Builder;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * Used by a data producer to open the consent requests of several of its UIDs, including all their BURs, for a data request.
 *
 * @CommentLastReviewed 2026-12-07
 */

@Schema(description = "Data transfer object used to open consent requests for several data producer UIDs and all their BURs")
@Builder
public record OpenConsentRequestsForUidsDto(

    @Schema(
        description = "UIDs of the data producer. Each must be accessible to the current user.",
        examples = {"[\"CHE101000001\", \"CHE101000002\"]"}
    )
    @NotNull
    @NotEmpty
    @Size(max = 50)
    List<
        @NotNull
        @Pattern(
            regexp = UidValidation.UID_REGEX,
            message = UidValidation.UID_FORMAT_MESSAGE
        )
        String> uids
) {
}
