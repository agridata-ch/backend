package ch.agridata.agreement.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Builder;
import lombok.With;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * Captures the minimal information of an opened consent request, along with how opening changed it.
 *
 * @CommentLastReviewed 2026-12-09
 */

@Schema(
    description = "Data transfer object representing a consent request of an open call, along with how the call changed it. "
        + "A UID consent request with BUR consent requests takes its state from them instead, so it may stay WITHDRAWN."
)
@Builder
@With
public record ConsentRequestOpenedDto(

    @Schema(
        description = "Unique identifier of the consent request",
        examples = {"3fa85f64-5717-4562-b3fc-2c963f66afa6"}
    )
    @NotNull
    UUID id,

    @Schema(
        description = "UID of the data producer",
        examples = {"CHE123456789"}
    )
    @NotNull
    String dataProducerUid,

    @Schema(
        description = "BUR of the data producer",
        examples = {"A12345678"}
    )
    String dataProducerBur,

    @Schema(description = "How opening changed the consent request")
    @NotNull
    ConsentRequestChangeEnum change
) {
}
