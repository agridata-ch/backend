package integration.datatransferv2;

import static integration.testutils.TestDataIdentifiers.ConsentRequest.BK68_CHE101000001;
import static integration.testutils.TestDataIdentifiers.ConsentRequest.BK68_CHE102000001;
import static integration.testutils.TestDataIdentifiers.ConsentRequest.BK68_CHE103000002;
import static integration.testutils.TestDataIdentifiers.ConsentRequest.BK68_CHE104000002;
import static integration.testutils.TestDataIdentifiers.DataProduct.UUID_C661EA48;
import static integration.testutils.TestDataIdentifiers.Uid.CHE101000001;
import static integration.testutils.TestDataIdentifiers.Uid.CHE102000001;
import static integration.testutils.TestDataIdentifiers.Uid.CHE103000001;
import static integration.testutils.TestDataIdentifiers.Uid.CHE103000002;
import static integration.testutils.TestDataIdentifiers.Uid.CHE104000002;
import static integration.testutils.TestDataIdentifiers.Uid.CHE105000001;
import static integration.testutils.TestUserEnum.CONSUMER_BIO_SUISSE;
import static integration.testutils.TestUserEnum.PRODUCER_A;
import static integration.testutils.TestUserEnum.PRODUCER_B;
import static integration.testutils.TestUserEnum.PRODUCER_C;
import static integration.testutils.TestUserEnum.PRODUCER_D;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agreement.controller.ConsentRequestController;
import ch.agridata.agreement.dto.ConsentRequestStateEnum;
import ch.agridata.datatransferv2.controller.DataTransferController;
import ch.agridata.datatransferv2.dto.ProducerIdentifier;
import ch.agridata.product.persistence.DataProductEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.client.WireMock;
import integration.testutils.AuthTestUtils;
import integration.testutils.TestDataIdentifiers.DataRequest;
import integration.testutils.TestDataIdentifiers.Identifier;
import integration.testutils.TestDataIdentifiers.Uid;
import integration.testutils.TestUserEnum;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.narayana.jta.QuarkusTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for the change detection endpoint. Tests the logic that returns producer IDs for which either a new
 * consent was granted or data has changed at the upstream provider.
 *
 * <p>Product under test: c661ea48 (R01 person data, UID_BASED_PRE_VALIDATION, AGIS change detection)
 * <p>Consumer: CONSUMER_BIO_SUISSE (data request BK68)
 * <p>Available consent requests in test data:
 * <ul>
 *   <li>BK68_CHE101000001 (GRANTED) – PRODUCER_A can decline</li>
 *   <li>BK68_CHE102000001 (DECLINED) – PRODUCER_B can grant</li>
 *   <li>BK68_CHE103000001 (WITHDRAWN) – no consent</li>
 *   <li>BK68_CHE103000002 (GRANTED) – PRODUCER_C can decline</li>
 *   <li>BK68_CHE104000002 (OPENED) – PRODUCER_D can grant</li>
 * </ul>
 *
 * @CommentLastReviewed 2026-11-27
 */
@QuarkusTest
@RequiredArgsConstructor
@ConnectWireMock
class ChangeDetectionTest {

  private static final Identifier<DataProductEntity> PRODUCT = UUID_C661EA48;

  private final Flyway flyway;
  private final ObjectMapper objectMapper;
  private final EntityManager entityManager;

  WireMock wireMock;

  @BeforeEach
  void setUp() {
    flyway.migrate();
    wireMock.resetToDefaultMappings();
  }

  @Test
  void givenNoGrantedConsents_whenGetModifiedProducers_thenReturnsEmpty() {
    // Initial state: CHE104000002 is OPENED (lastStateChangeDate=null → excluded from "all granted")
    mockProviderReturning(List.of(CHE104000002.name()));
    // Initial state: CHE101000001 and CHE103000002 are GRANTED
    updateConsentStatus(BK68_CHE101000001, PRODUCER_A, ConsentRequestStateEnum.DECLINED);
    updateConsentStatus(BK68_CHE103000002, PRODUCER_C, ConsentRequestStateEnum.DECLINED);

    var result = getModifiedProducers("1970-01-01");

    assertThat(result).isEmpty();
  }

  @Test
  void givenNewlyGrantedConsent_andNoProviderChanges_thenNewConsentIsReturned() {
    grantConsent(BK68_CHE104000002, PRODUCER_D);
    mockProviderReturning(List.of());

    var result = getModifiedProducers("1970-01-01");

    assertThat(result).containsExactlyInAnyOrder(
        new ProducerIdentifier(CHE101000001.name(), null),
        new ProducerIdentifier(CHE103000002.name(), null),
        new ProducerIdentifier(CHE104000002.name(), null));
  }

  @Test
  void givenGrantedConsentAndProviderChange_whenSinceInFuture_thenProviderChangeIsReturned() {
    // Grant CHE104000002 so it appears in "all granted since EPOCH"
    // Use a future since so it does NOT appear as "new consent"
    // → the UID must come from the provider-changes channel
    grantConsent(BK68_CHE104000002, PRODUCER_D);
    mockProviderReturning(List.of(CHE104000002.name()));

    var result = getModifiedProducers("2099-01-01");

    assertThat(result).containsExactly(new ProducerIdentifier(CHE104000002.name(), null));
  }

  @Test
  void givenProviderChangeForUidWithoutConsent_thenUidIsNotReturned() {
    // The consent request for CHE103000001 on BK68 was withdrawn by the consumer and CHE105000001 has no consent request at all,
    // so even though the provider reports a change, both are excluded
    grantConsent(BK68_CHE104000002, PRODUCER_D);
    mockProviderReturning(List.of(CHE103000001.name(), CHE105000001.name()));

    var result = getModifiedProducers("2099-01-01");

    assertThat(result).isEmpty();
  }

  @Test
  void givenDeclinedConsent_andProviderReportsChange_thenUidIsNotReturned() {
    grantConsent(BK68_CHE104000002, PRODUCER_D);
    updateConsentStatus(BK68_CHE104000002, PRODUCER_D, ConsentRequestStateEnum.DECLINED);
    updateConsentStatus(BK68_CHE101000001, PRODUCER_A, ConsentRequestStateEnum.DECLINED);
    updateConsentStatus(BK68_CHE103000002, PRODUCER_C, ConsentRequestStateEnum.DECLINED);
    mockProviderReturning(List.of(CHE104000002.name()));

    var result = getModifiedProducers("1970-01-01");

    assertThat(result).isEmpty();
  }

  @Test
  void givenFourGrantedConsents_andProviderReportsOnlyOne_thenBothChannelsMergedCorrectly() {
    // CHE101000001: currently GRANTED
    // CHE102000001: currently DECLINED → GRANTED
    // CHE103000002: currently GRANTED
    // CHE104000002: currently OPENED → GRANTED
    // Provider reports only CHE101000001 as changed data
    // → CHE101000001 comes from provider channel, the others come from new-consent channel
    grantConsent(BK68_CHE102000001, PRODUCER_B);
    grantConsent(BK68_CHE104000002, PRODUCER_D);
    mockProviderReturning(List.of(CHE101000001.name()));

    var result = getModifiedProducers("1970-01-01");

    assertThat(result).extracting(ProducerIdentifier::uid)
        .containsExactlyInAnyOrder(CHE101000001.name(), CHE102000001.name(), CHE103000002.name(), CHE104000002.name());
  }

  @Test
  void givenGrantedBurConsentAndNoGrantedUidConsent_thenUidIsNotReturned() {
    // Only UID consent requests count: the granted BUR consent request of CHE104000002 (OPENED) must be ignored
    insertBurConsentRequest(CHE104000002, "A99940003", "GRANTED");
    mockProviderReturning(List.of());

    var result = getModifiedProducers("1970-01-01");

    assertThat(result).containsExactlyInAnyOrder(
        new ProducerIdentifier(CHE101000001.name(), null),
        new ProducerIdentifier(CHE103000002.name(), null));
  }

  @Test
  void givenGrantedBurConsent_thenCascadedUidConsentIsReturned() {
    // Granting the only BUR consent request of CHE102000001 (DECLINED) cascades GRANTED to its UID consent request
    var burConsentRequestId = insertBurConsentRequest(CHE102000001, "A99920004", "OPENED");
    grantConsent(burConsentRequestId, PRODUCER_B);
    mockProviderReturning(List.of());

    var result = getModifiedProducers("1970-01-01");

    assertThat(result).containsExactlyInAnyOrder(
        new ProducerIdentifier(CHE101000001.name(), null),
        new ProducerIdentifier(CHE102000001.name(), null),
        new ProducerIdentifier(CHE103000002.name(), null));
  }

  @Test
  void givenProviderReturnsAlreadyKnownUid_thenNoDuplicateInResult() {
    // CHE104000002 is both a new consent and reported by the provider → should appear exactly once
    grantConsent(BK68_CHE104000002, PRODUCER_D);
    mockProviderReturning(List.of(CHE104000002.name()));

    var result = getModifiedProducers("1970-01-01");

    assertThat(result)
        .hasSize(3)
        .containsExactlyInAnyOrder(
            new ProducerIdentifier(CHE101000001.name(), null),
            new ProducerIdentifier(CHE103000002.name(), null),
            new ProducerIdentifier(CHE104000002.name(), null));
  }

  private List<ProducerIdentifier> getModifiedProducers(String since) {
    return AuthTestUtils.requestAs(CONSUMER_BIO_SUISSE)
        .queryParam("since", since)
        .when().get(DataTransferController.PATH + "/product/" + PRODUCT + "/modified-producers")
        .then().statusCode(200)
        .extract().as(new TypeRef<>() {
        });
  }

  /**
   * Inserts a BUR consent request into BK68 with native SQL, as the test data of BK68 contains UID consent requests only.
   */
  private UUID insertBurConsentRequest(Uid uid, String bur, String state) {
    var id = UUID.randomUUID();
    QuarkusTransaction.requiringNew().run(() -> entityManager.createNativeQuery("""
            INSERT INTO consent_request
              (id, archived, created_at, modified_at, data_producer_uid, data_producer_bur, state_code, data_request_id,
               request_date, last_state_change_date, uid_bur_relation_since)
            VALUES
              (:id, false, NOW(), NOW(), :uid, :bur, :state, :dataRequestId,
               NOW(), NOW(), '2000-01-01 00:00:00'::timestamp)
            """)
        .setParameter("id", id)
        .setParameter("uid", uid.name())
        .setParameter("bur", bur)
        .setParameter("state", state)
        .setParameter("dataRequestId", DataRequest.BK68.uuid())
        .executeUpdate());
    return id;
  }

  private void grantConsent(Object consentId, TestUserEnum producer) {
    updateConsentStatus(consentId, producer, ConsentRequestStateEnum.GRANTED);
  }

  private void updateConsentStatus(Object consentId, TestUserEnum producer, ConsentRequestStateEnum state) {
    AuthTestUtils.requestAs(producer).contentType(ContentType.JSON)
        .body(String.format("\"%s\"", state))
        .when().put(ConsentRequestController.PATH + "/" + consentId + "/status")
        .then().statusCode(204);
  }

  @SneakyThrows
  private void mockProviderReturning(List<String> uids) {
    wireMock.register(WireMock.get(WireMock.urlPathMatching(".*/register-data/.*"))
        .willReturn(WireMock.aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody(objectMapper.writeValueAsString(uids))));
  }
}
