package integration.agreement;

import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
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
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestsOfDataRequestConsumerFundamentalViewTest {

  private final ConsentRequestFundamentalViewRepository consentRequestFundamentalViewRepository;
  private final ConsentRequestMapper consentRequestMapper;

  @Test
  void givenConsumer_whenRequestingConsentRequestsOfOwnDataRequest_thenAllConsentRequestsReturned() {
    // BK68 belongs to the CONSUMER_BIO_SUISSE test user and has 6 consent requests.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.BK68 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    var expectedItems = consentRequestFundamentalViewRepository.findByIds(List.of(
            ConsentRequest.BK68_CHE101000001.uuid(),
            ConsentRequest.BK68_CHE102000001.uuid(),
            ConsentRequest.BK68_CHE102000002.uuid(),
            ConsentRequest.BK68_CHE103000001.uuid(),
            ConsentRequest.BK68_CHE103000002.uuid(),
            ConsentRequest.BK68_CHE104000002.uuid())).stream()
        .map(consentRequestMapper::toConsentRequestFundamentalViewDto)
        .toList();

    assertThat(response.items()).usingRecursiveComparison().ignoringCollectionOrder().isEqualTo(expectedItems);
    assertThat(response.totalItems()).isEqualTo(6);
    assertThat(response.currentPage()).isZero();
  }

  @Test
  void givenConsumer_whenRequestingConsentRequestsOfOwnDataRequest_thenTerminatedUidBurRelationExcluded() {
    // EN31 has a consent request with a terminated UID/BUR relation (uid_bur_relation_until set).
    // The consumer must not see it, so only the 14 current consent requests are returned.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.EN31 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(response.items())
        .extracting(ConsentRequestFundamentalViewDto::id)
        .doesNotContain(ConsentRequest.EN31_CHE101000001_A99910006.uuid());
    assertThat(response.totalItems()).isEqualTo(14);
  }

  @Test
  void givenConsumer_whenFilteringByLastModifiedFromFarInFuture_thenEmptyResultReturned() {
    // All test data has modifiedAt <= NOW(), so a far-future filter must yield an empty result.
    PageResponseDto<ConsentRequestFundamentalViewDto> response = AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .queryParam("lastModifiedFrom", "9999-12-31T00:00:00")
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.BK68 + "/consent-requests")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });

    assertThat(response.items()).isEmpty();
    assertThat(response.totalItems()).isZero();
  }

  @Test
  void givenConsumer_whenRequestingDataRequestOfDifferentConsumer_thenNotFound() {
    // SQ83 does not belong to the CONSUMER_BIO_SUISSE test user.
    AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .when().get(DataRequestController.PATH_V1 + "/" + TestDataIdentifiers.DataRequest.SQ83 + "/consent-requests")
        .then().statusCode(404);
  }
}
