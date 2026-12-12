package ch.agridata.agreement.service;

import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.OPENED;
import static ch.agridata.auditing.api.EntityTypeEnum.CONSENT_REQUEST;
import static ch.agridata.auditing.api.EntityTypeEnum.DATA_REQUEST;
import static org.mockito.Mockito.verify;

import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.auditing.api.ActionEnum;
import ch.agridata.auditing.api.AuditingApi;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for {@link AuditingService}. Verifies which audit action is logged for a consent request state change.
 *
 * @CommentLastReviewed 2026-12-09
 */
@ExtendWith(MockitoExtension.class)
class AuditingServiceTest {

  @Mock
  private AuditingApi auditingApi;

  @InjectMocks
  private AuditingService auditingService;

  @Test
  void givenDataRequestSumitted_whenLogCreated_thenCreatedIsLogged() {
    var id = UUID.randomUUID();

    auditingService.logDataRequestSubmitted(id);

    verify(auditingApi).logUserAction(ActionEnum.DATA_REQUEST_SUBMITTED, DATA_REQUEST, id);
  }

  @ParameterizedTest
  @CsvSource(
      {
          "WITHDRAWN, CONSENT_REQUEST_REOPENED",
          "GRANTED, CONSENT_REQUEST_DECISION_REVERTED",
          "DECLINED, CONSENT_REQUEST_DECISION_REVERTED"
      }
  )
  void givenChangeToOpened_whenLogStateChange_thenActionDependsOnPreviousState(
      ConsentRequestEntity.StateEnum previousState,
      ActionEnum expectedAction
  ) {
    var consentRequest = ConsentRequestEntity.builder().id(UUID.randomUUID()).stateCode(OPENED).build();

    auditingService.logConsentRequestStateChange(consentRequest, previousState);

    verify(auditingApi).logUserAction(expectedAction, CONSENT_REQUEST, consentRequest.getId());
  }

  @ParameterizedTest
  @CsvSource(
      {
          "GRANTED, CONSENT_REQUEST_GRANTED",
          "DECLINED, CONSENT_REQUEST_DECLINED",
          "WITHDRAWN, CONSENT_REQUEST_WITHDRAWN"
      }
  )
  void givenChangeToOtherState_whenLogStateChange_thenActionDependsOnNewState(
      ConsentRequestEntity.StateEnum newState,
      ActionEnum expectedAction
  ) {
    var consentRequest = ConsentRequestEntity.builder().id(UUID.randomUUID()).stateCode(newState).build();

    auditingService.logConsentRequestStateChange(consentRequest, OPENED);

    verify(auditingApi).logUserAction(expectedAction, CONSENT_REQUEST, consentRequest.getId());
  }
}
