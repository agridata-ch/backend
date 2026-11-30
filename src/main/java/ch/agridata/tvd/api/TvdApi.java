package ch.agridata.tvd.api;

import ch.agridata.tvd.dto.TvdEquidOwnerUidDto;
import ch.agridata.tvd.dto.TvdLegalUnitDto;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;

/**
 * Defines the public API for accessing TVD equid owner information within the application.
 * Provides methods to fetch legal unit records for a given AGATE login ID and the legal unit (name and address) for a given UID.
 *
 * @CommentLastReviewed 2026-12-01
 */
public interface TvdApi {

  List<TvdEquidOwnerUidDto.Data> fetchEquidOwnerLegalUnits(@NonNull String agateLoginId);

  /**
   * Returns the legal unit with name and address, or empty if TVD does not know the UID or is unavailable.
   */
  Optional<TvdLegalUnitDto> fetchLegalUnit(@NonNull String uid);
}
