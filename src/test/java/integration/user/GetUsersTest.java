package integration.user;

import static integration.testutils.TestUserEnum.PRODUCER_B;
import static integration.testutils.TestUserEnum.SUPPORT;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agreement.controller.ConsentRequestController;
import ch.agridata.common.dto.PageResponseDto;
import ch.agridata.user.controller.UserController;
import ch.agridata.user.dto.UserInfoDto;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestUserEnum;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.core.MediaType;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class GetUsersTest {
  private final Flyway flyway;
  private final EntityManager em;
  private static final int TOTAL_PRODUCERS = 60;

  @Test
  void givenProducers_getProducers_returnsFirstProducerPage() {
    var pageSize = 10;
    var page = 0;

    var actualResult = AuthTestUtils.requestAs(SUPPORT)
        .queryParam("size", pageSize)
        .queryParam("page", page)
        .when()
        .get(UserController.PATH + "/producers").then().statusCode(200)
        .extract()
        .as(new TypeRef<PageResponseDto<UserInfoDto>>() {
        });
    assertThat(actualResult.items()).hasSize(pageSize);
    assertThat(actualResult.currentPage()).isZero();
    assertThat(actualResult.totalItems()).isEqualTo(TOTAL_PRODUCERS);
  }

  @Test
  void givenProducers_getProducers_returnsLastProducerPage() {
    var pageSize = 7;
    var lastPage = Math.floorDiv(TOTAL_PRODUCERS - 1, pageSize);
    var expectedRemainingElements = TOTAL_PRODUCERS - lastPage * pageSize;

    var actualResult = AuthTestUtils.requestAs(SUPPORT)
        .queryParam("size", pageSize)
        .queryParam("page", lastPage)
        .when()
        .get(UserController.PATH + "/producers").then().statusCode(200)
        .extract()
        .as(new TypeRef<PageResponseDto<UserInfoDto>>() {
        });
    assertThat(expectedRemainingElements).isBetween(1, pageSize - 1);
    assertThat(actualResult.items()).hasSize(expectedRemainingElements);
    assertThat(actualResult.currentPage()).isEqualTo(lastPage);
  }

  @Test
  void givenProducerWithNameJohnSmith_getProducers_returnsProducer() {
    var actualResult = AuthTestUtils.requestAs(SUPPORT)
        .given()
        .queryParams("searchTerm", "sm Jo")
        .when()
        .get(UserController.PATH + "/producers").then().statusCode(200)
        .extract()
        .as(new TypeRef<PageResponseDto<UserInfoDto>>() {
        });
    assertThat(actualResult.items()).hasSize(1);
  }

  @Test
  void givenSortByMobileNumber_getProducers_returnsOk() {
    AuthTestUtils.requestAs(SUPPORT)
        .queryParam("sortBy", "mobileNumber")
        .when()
        .get(UserController.PATH + "/producers")
        .then()
        .statusCode(200);
  }

  @Test
  void givenNewProducer_whenFirstRequest_thenProducerCreatedWithAllUserData() {
    QuarkusTransaction.requiringNew().run(() -> em.createNativeQuery("DELETE FROM users WHERE agate_login_id = :agateLoginId")
        .setParameter("agateLoginId", PRODUCER_B.getAgateLoginId())
        .executeUpdate());

    // Any authenticated request of an unknown user creates the user record and fills it with the data of the token
    AuthTestUtils.requestAs(PRODUCER_B)
        .header("Content-Type", MediaType.APPLICATION_JSON)
        .when()
        .get(ConsentRequestController.PATH)
        .then()
        .statusCode(200);

    assertMostRecentlyLoggedInProducerHasAllUserData(PRODUCER_B);
  }

  @Test
  void givenRecentlyLoggedInProducer_getProducers_returnsProducerWithAllUserData() {
    // Fetching the user info on login updates the user record with the data of the token and the last login date
    AuthTestUtils.requestAs(PRODUCER_B)
        .header("Content-Type", MediaType.APPLICATION_JSON)
        .when()
        .get(UserController.PATH + "/user-info")
        .then()
        .statusCode(200);

    assertMostRecentlyLoggedInProducerHasAllUserData(PRODUCER_B);
  }

  private static void assertMostRecentlyLoggedInProducerHasAllUserData(TestUserEnum expectedProducer) {
    var actualResult = AuthTestUtils.requestAs(SUPPORT)
        .queryParam("size", 10)
        .queryParam("page", 0)
        .queryParams("sortBy", "-lastLoginDate")
        .when()
        .get(UserController.PATH + "/producers").then().statusCode(200)
        .extract()
        .as(new TypeRef<PageResponseDto<UserInfoDto>>() {
        });

    var producer = actualResult.items().getFirst();

    assertThat(producer.ktIdP()).isEqualTo(expectedProducer.getKtIdP());
    assertThat(producer.lastLoginDate()).isBetween(LocalDateTime.now().minusSeconds(5), LocalDateTime.now().plusSeconds(5));
    assertThat(
        List.of(
            producer.addressCountry(),
            producer.addressLocality(),
            producer.addressPostalCode(),
            producer.addressStreet(),
            producer.email(),
            producer.familyName(),
            producer.givenName(),
            producer.phoneNumber(),
            producer.mobileNumber()
        ))
        .isNotEmpty()
        .allSatisfy(field -> assertThat(field).isNotBlank());
  }
}
