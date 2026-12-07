package ch.agridata.agreement.service;

import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.DECLINED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.GRANTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.LEGALLY_PERMITTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.OPENED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.WITHDRAWN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import ch.agridata.agreement.persistence.DataRequestEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for the derivation of the UID consent request state from its active BUR consent requests. The UID consent request is the
 * parent of its BUR consent requests: once BUR consent requests exist, the UID state follows them with the precedence
 * {@code LEGALLY_PERMITTED > GRANTED > DECLINED > OPENED}, and is only WITHDRAWN if all BUR consent requests are. The sync returns the
 * previous UID state if it changed it, so callers can report e.g. a UID consent request reopened by its BURs.
 *
 * @CommentLastReviewed 2026-12-09
 */
@ExtendWith(MockitoExtension.class)
class ConsentRequestSyncServiceTest {

  private static final UUID DATA_REQUEST_ID = UUID.randomUUID();
  private static final String UID = "CHE123456789";
  private static final String BUR1 = "A99910001";
  private static final String BUR2 = "A99910002";

  @Mock
  private ConsentRequestRepository consentRequestRepository;
  @Mock
  private AuditingService auditingService;
  @InjectMocks
  private ConsentRequestSyncService service;

  private ConsentRequestEntity row(String bur, ConsentRequestEntity.StateEnum state) {
    return ConsentRequestEntity.builder()
        .id(UUID.randomUUID())
        .dataRequest(DataRequestEntity.builder().id(DATA_REQUEST_ID).build())
        .dataProducerUid(UID)
        .dataProducerBur(bur)
        .stateCode(state)
        .build();
  }

  private void givenUidRowAndBurRows(ConsentRequestEntity uidRow, ConsentRequestEntity... burRows) {
    lenient().when(consentRequestRepository.findAndLockUidBasedByDataRequestIdAndDataProducerUid(DATA_REQUEST_ID, UID))
        .thenReturn(Optional.ofNullable(uidRow));
    var active = new ArrayList<ConsentRequestEntity>();
    if (uidRow != null) {
      active.add(uidRow);
    }
    active.addAll(List.of(burRows));
    lenient().when(consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(DATA_REQUEST_ID, UID))
        .thenReturn(active);
  }

  private Optional<ConsentRequestEntity.StateEnum> sync() {
    return service.syncUidConsentRequestStateWithBurConsentRequests(DATA_REQUEST_ID, UID);
  }

  @Test
  void throwsWhenNoUidConsentRequestExists() {
    // A BUR consent request always has a parent UID consent request, so a missing one is a bug
    when(consentRequestRepository.findAndLockUidBasedByDataRequestIdAndDataProducerUid(DATA_REQUEST_ID, UID))
        .thenReturn(Optional.empty());

    assertThatThrownBy(this::sync).isInstanceOf(IllegalStateException.class);
    verify(auditingService, never()).logConsentRequestStateChange(any(), any());
  }

  @Test
  void withoutBurConsentRequests_isNoOp() {
    // A plain UID consent request without BURs keeps its own state, it is changed directly instead
    var uidRow = row(null, WITHDRAWN);
    givenUidRowAndBurRows(uidRow);

    assertThat(sync()).isEmpty();
    assertThat(uidRow.getStateCode()).isEqualTo(WITHDRAWN);
    verify(auditingService, never()).logConsentRequestStateChange(any(), any());
  }

  @Test
  void anyLegallyPermittedBur_rollsUpToLegallyPermitted() {
    var uidRow = row(null, OPENED);
    givenUidRowAndBurRows(uidRow, row(BUR1, LEGALLY_PERMITTED), row(BUR2, GRANTED));

    assertThat(sync()).contains(OPENED);
    assertThat(uidRow.getStateCode()).isEqualTo(LEGALLY_PERMITTED);
    verify(auditingService).logConsentRequestStateChange(uidRow, OPENED);
  }

  @Test
  void anyGrantedBur_rollsUpToGranted() {
    // One granted farm is enough for the data producer to count as having granted
    var uidRow = row(null, OPENED);
    givenUidRowAndBurRows(uidRow, row(BUR1, GRANTED), row(BUR2, DECLINED));

    assertThat(sync()).contains(OPENED);
    assertThat(uidRow.getStateCode()).isEqualTo(GRANTED);
    verify(auditingService).logConsentRequestStateChange(uidRow, OPENED);
  }

  @Test
  void noGrantedButDeclinedBur_rollsUpToDeclined() {
    var uidRow = row(null, GRANTED);
    givenUidRowAndBurRows(uidRow, row(BUR1, DECLINED), row(BUR2, OPENED));

    assertThat(sync()).contains(GRANTED);
    assertThat(uidRow.getStateCode()).isEqualTo(DECLINED);
    verify(auditingService).logConsentRequestStateChange(uidRow, GRANTED);
  }

  @Test
  void allBursOpened_rollsUpToOpened() {
    var uidRow = row(null, GRANTED);
    givenUidRowAndBurRows(uidRow, row(BUR1, OPENED), row(BUR2, OPENED));

    assertThat(sync()).contains(GRANTED);
    assertThat(uidRow.getStateCode()).isEqualTo(OPENED);
    verify(auditingService).logConsentRequestStateChange(uidRow, GRANTED);
  }

  @Test
  void allBursWithdrawn_rollsUpToWithdrawn() {
    // Only when the consumer withdrew every farm is the data producer as a whole withdrawn
    var uidRow = row(null, GRANTED);
    givenUidRowAndBurRows(uidRow, row(BUR1, WITHDRAWN), row(BUR2, WITHDRAWN));

    assertThat(sync()).contains(GRANTED);
    assertThat(uidRow.getStateCode()).isEqualTo(WITHDRAWN);
    verify(auditingService).logConsentRequestStateChange(uidRow, GRANTED);
  }

  @Test
  void someBursWithdrawn_rollsUpByRemainingBurs() {
    // Withdrawn farms are ignored as long as another farm is still requested
    var uidRow = row(null, GRANTED);
    givenUidRowAndBurRows(uidRow, row(BUR1, WITHDRAWN), row(BUR2, DECLINED));

    assertThat(sync()).contains(GRANTED);
    assertThat(uidRow.getStateCode()).isEqualTo(DECLINED);
    verify(auditingService).logConsentRequestStateChange(uidRow, GRANTED);
  }

  @Test
  void withdrawnUid_withReopenedBur_isReopenedAndReturnsWithdrawn() {
    // Reopening a farm of a fully withdrawn data producer reopens the data producer as well; the returned previous state lets the
    // opening service report the UID consent request as REOPENED
    var uidRow = row(null, WITHDRAWN);
    givenUidRowAndBurRows(uidRow, row(BUR1, OPENED), row(BUR2, WITHDRAWN));

    assertThat(sync()).contains(WITHDRAWN);
    assertThat(uidRow.getStateCode()).isEqualTo(OPENED);
    verify(auditingService).logConsentRequestStateChange(uidRow, WITHDRAWN);
  }

  @Test
  void targetStateEqualsCurrent_isNoOp() {
    var uidRow = row(null, GRANTED);
    givenUidRowAndBurRows(uidRow, row(BUR1, GRANTED));

    assertThat(sync()).isEmpty();
    assertThat(uidRow.getStateCode()).isEqualTo(GRANTED);
    verify(auditingService, never()).logConsentRequestStateChange(any(), any());
  }
}
