package ch.agridata.tvd.dto;

import jakarta.annotation.Nullable;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.Builder;

/**
 * DTO representing the response of the TVD Animal Tracing API for a single legal unit by UID. It contains the UID, the first and last name
 * and the address. The address is not delivered by TVD yet.
 *
 * @CommentLastReviewed 2026-12-02
 */
@Builder
public record TvdLegalUnitDto(
    String uid,
    @Nullable String firstName,
    String lastName,
    @Nullable Address address
) {

  public String getDisplayName() {
    return Stream.of(firstName, lastName)
        .filter(string -> string != null && !string.isBlank())
        .map(String::trim)
        .collect(Collectors.joining(" "));
  }

  /**
   * DTO representing the address of a legal unit as returned by the TVD API.
   *
   * @CommentLastReviewed 2026-12-01
   */
  @Builder
  public record Address(
      @Nullable String street,
      @Nullable String houseNumber,
      String zipCode,
      String town,
      String country,
      @Nullable Integer postOfficeBoxNumber,
      @Nullable String postOfficeBoxText,
      @Nullable String attentionOfAddressLine
  ) {
  }
}
