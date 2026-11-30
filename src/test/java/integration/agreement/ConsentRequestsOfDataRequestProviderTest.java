package integration.agreement;

import static integration.testutils.TestUserEnum.PROVIDER_1;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agreement.controller.DataRequestController;
import ch.agridata.agreement.dto.ConsentRequestFundamentalViewDto;
import ch.agridata.agreement.mapper.ConsentRequestMapper;
import ch.agridata.agreement.persistence.ConsentRequestFundamentalViewRepository;
import ch.agridata.common.dto.PageResponseDto;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers;
import integration.testutils.TestDataIdentifiers.ConsentRequest;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestsOfDataRequestProviderTest {

  private final ConsentRequestFundamentalViewRepository consentRequestFundamentalViewRepository;
  private final ConsentRequestMapper consentRequestMapper;

  @Test
  void givenProvider_whenRequestingConsentRequestsOfOwnDataRequest_thenAllConsentRequestsReturned() {
    // SQ83 belongs to the BLW/AGIS provider (uid=CHE113614519), which is the PROVIDER test user.
    // It has 6 consent requests.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(PROVIDER_1)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var expectedItems = consentRequestFundamentalViewRepository.findByIds(List.of(
            ConsentRequest.SQ83_CHE101000001.uuid(),
            ConsentRequest.SQ83_CHE102000001.uuid(),
            ConsentRequest.SQ83_CHE102000002.uuid(),
            ConsentRequest.SQ83_CHE103000001.uuid(),
            ConsentRequest.SQ83_CHE103000002.uuid(),
            ConsentRequest.SQ83_CHE104000002.uuid())).stream()
        .map(consentRequestMapper::toConsentRequestFundamentalViewDto)
        .toList();

    assertThat(response.items()).usingRecursiveComparison().ignoringCollectionOrder().isEqualTo(expectedItems);
    assertThat(response.totalItems()).isEqualTo(6);
    assertThat(response.currentPage()).isZero();
  }

  @Test
  void givenProvider_whenRequestingWithPagination_thenCorrectPageAndMetadataReturned() {
    // SQ83 has 6 consent requests. With page=0 and size=2 we expect a partial page.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(PROVIDER_1)
        .queryParam("page", 0)
        .queryParam("size", 2)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(response.items()).hasSize(2);
    assertThat(response.totalItems()).isEqualTo(6);
    assertThat(response.totalPages()).isEqualTo(3);
    assertThat(response.currentPage()).isZero();
    assertThat(response.pageSize()).isEqualTo(2);
  }

  @Test
  void givenProvider_whenFilteringByLastModifiedFromFarInFuture_thenEmptyResultReturned() {
    // All test data has modifiedAt <= NOW(), so a far-future filter must yield an empty result.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(PROVIDER_1)
        .queryParam("lastModifiedFrom", "9999-12-31T00:00:00")
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(response.items()).isEmpty();
    assertThat(response.totalItems()).isZero();
  }

  @Test
  void givenProvider_whenRequestingWithoutSortBy_thenSortedByLastModifiedDateTimeDescending() {
    // No sortBy means the controller falls back to "-lastModifiedDateTime" (DataRequestController line 159):
    // newest lastModifiedDateTime first. SQ83's consent requests carry distinct modified_at values.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(PROVIDER_1)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(response.items())
        .extracting(ConsentRequestFundamentalViewDto::lastModifiedDateTime)
        .isSortedAccordingTo(Comparator.reverseOrder());
    assertThat(response.items())
        .extracting(ConsentRequestFundamentalViewDto::id)
        .containsExactly(
            ConsentRequest.SQ83_CHE101000001.uuid(), // 1 day ago
            ConsentRequest.SQ83_CHE103000001.uuid(), // 2 days ago
            ConsentRequest.SQ83_CHE102000001.uuid(), // 5 days ago
            ConsentRequest.SQ83_CHE102000002.uuid(), // 10 days ago
            ConsentRequest.SQ83_CHE103000002.uuid(), // 20 days ago
            ConsentRequest.SQ83_CHE104000002.uuid()  // 60 days ago
        );
  }

  @Test
  void givenProvider_whenSortingByLastModifiedDateTimeAscending_thenOrderedOldestFirst() {
    // The DTO exposes "lastModifiedDateTime"; sorting by that name must be honoured (DIGIB2-617),
    // producing the reverse of the default descending order.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(PROVIDER_1)
        .queryParam("sortBy", "lastModifiedDateTime")
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(response.items())
        .extracting(ConsentRequestFundamentalViewDto::lastModifiedDateTime)
        .isSorted();
    assertThat(response.items())
        .extracting(ConsentRequestFundamentalViewDto::id)
        .containsExactly(
            ConsentRequest.SQ83_CHE104000002.uuid(), // 60 days ago
            ConsentRequest.SQ83_CHE103000002.uuid(), // 20 days ago
            ConsentRequest.SQ83_CHE102000002.uuid(), // 10 days ago
            ConsentRequest.SQ83_CHE102000001.uuid(), // 5 days ago
            ConsentRequest.SQ83_CHE103000001.uuid(), // 2 days ago
            ConsentRequest.SQ83_CHE101000001.uuid()  // 1 day ago
        );
  }

  @Test
  void givenProvider_whenSortingByInternalModifiedAtFieldName_thenBadRequest() {
    // The internal entity field "modifiedAt" is no longer a valid sort key after aligning with the DTO name (DIGIB2-617).
    AuthTestUtils.requestAs(PROVIDER_1)
        .queryParam("sortBy", "modifiedAt")
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(400);
  }

  @Test
  void givenProvider_whenRequestingDataRequestOfDifferentProvider_thenNotFound() {
    // UG75 uses the TVD/IDENTITAS data source system (uid=CHE105031830).
    // The PROVIDER test user is BLW (uid=CHE113614519) and must not see it.
    AuthTestUtils.requestAs(PROVIDER_1)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.UG75 + "/consent-requests")
        .then().statusCode(404);
  }
}
