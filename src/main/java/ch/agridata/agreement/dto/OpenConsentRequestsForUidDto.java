package ch.agridata.agreement.dto;

import ch.agridata.common.validation.BurValidation;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import lombok.Builder;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * Used by a data consumer to open the consent requests of a single data producer UID (and optionally its BURs) for a data request.
 * Missing BURs are treated as an empty list.
 *
 * @CommentLastReviewed 2026-12-08
 */

@Schema(description = "Data transfer object used to open consent requests for a data producer UID and optionally its BURs")
@Builder
public record OpenConsentRequestsForUidDto(

    @Schema(
        description = "Optional BURs of the data producer. Without BURs, only the UID consent request is opened. With BURs, their "
            + "consent requests are opened as well, and the UID consent request then takes its state from them. BURs may only be "
            + "provided if the data request contains at least one BUR-based data product, and each must belong to the UID in AGIS.",
        examples = {"[\"A12345678\", \"A12345679\"]"}
    )
    List<
        @NotNull
        @Pattern(
            regexp = BurValidation.BUR_REGEX,
            message = BurValidation.BUR_FORMAT_MESSAGE
        )
        String> burs
) {

  public OpenConsentRequestsForUidDto {
    burs = burs == null ? List.of() : burs;
  }
}
