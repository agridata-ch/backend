package ch.agridata.agreement.service;

import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.WITHDRAWN;
import static ch.agridata.agreement.persistence.DataRequestEntity.DataRequestStateEnum.TO_BE_SIGNED_BY_CONSUMER;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_DECISION_REVERTED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_DECLINED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_GRANTED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_REOPENED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_WITHDRAWN;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_COLLECTIVE_SIGNATURE_FOR_CONSUMER_CHOSEN;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_COLLECTIVE_SIGNATURE_FOR_PROVIDER_CHOSEN;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_FIRST_CONSUMER_SLOT_SIGNED;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_FIRST_PROVIDER_SLOT_SIGNED;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_INDIVIDUAL_SIGNATURE_FOR_CONSUMER_CHOSEN;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_INDIVIDUAL_SIGNATURE_FOR_PROVIDER_CHOSEN;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_PDF_ELECTRONICALLY_SIGNED;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_SECOND_CONSUMER_SLOT_SIGNED;
import static ch.agridata.auditing.api.ActionEnum.CONTRACT_SECOND_PROVIDER_SLOT_SIGNED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_ACTIVATED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_APPROVED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_COLLECTIVE_SIGNATURE_SET_FOR_CONSUMER;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_COLLECTIVE_SIGNATURE_SET_FOR_PROVIDER;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_PAUSED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_REACTIVATED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_REJECTED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_RELEASED_BY_CONSUMER;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_RELEASED_BY_PROVIDER;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_SUBMITTED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_TERMINATED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_TERMINATION_PERIOD_STARTED;
import static ch.agridata.auditing.api.ActionEnum.DATA_REQUEST_WITHDRAWN;
import static ch.agridata.auditing.api.EntityTypeEnum.CONSENT_REQUEST;
import static ch.agridata.auditing.api.EntityTypeEnum.CONTRACT_REVISION;
import static ch.agridata.auditing.api.EntityTypeEnum.DATA_REQUEST;

import ch.agridata.agreement.dto.SignatureSlotCodeEnum;
import ch.agridata.agreement.dto.SignatureTypeEnum;
import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.auditing.api.ActionEnum;
import ch.agridata.auditing.api.AuditingApi;
import ch.agridata.auditing.api.EntityTypeEnum;
import ch.agridata.common.security.SystemActorEnum;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

/**
 * Manages auditing concerns for requests. It records actions to ensure traceability.
 *
 * @CommentLastReviewed 2026-12-14
 */

@ApplicationScoped
@RequiredArgsConstructor
public class AuditingService {

  private final AuditingApi api;

  /**
   * Logs the state change of a consent request. A change to OPENED is a reopening if the consent request was withdrawn, otherwise a revert
   * of the data producer's decision.
   */
  public void logConsentRequestStateChange(ConsentRequestEntity consentRequest, ConsentRequestEntity.StateEnum previousState) {
    var id = consentRequest.getId();
    var newState = consentRequest.getStateCode();
    switch (newState) {
      case GRANTED -> api.logUserAction(CONSENT_REQUEST_GRANTED, CONSENT_REQUEST, id);
      case DECLINED -> api.logUserAction(CONSENT_REQUEST_DECLINED, CONSENT_REQUEST, id);
      case OPENED -> api.logUserAction(
          previousState == WITHDRAWN ? CONSENT_REQUEST_REOPENED : CONSENT_REQUEST_DECISION_REVERTED, CONSENT_REQUEST, id
      );
      case WITHDRAWN -> api.logUserAction(CONSENT_REQUEST_WITHDRAWN, CONSENT_REQUEST, id);
    }
  }

  /**
   * Logs a state change of a UID consent request that was derived from its BUR consent requests, as a system action so that no decision
   * is attributed to a user. A change to OPENED is always a reopening, as no data producer reverted a decision.
   */
  public void logConsentRequestStateSynced(ConsentRequestEntity consentRequest) {
    var action = switch (consentRequest.getStateCode()) {
      case GRANTED -> CONSENT_REQUEST_GRANTED;
      case DECLINED -> CONSENT_REQUEST_DECLINED;
      case OPENED -> CONSENT_REQUEST_REOPENED;
      case WITHDRAWN -> CONSENT_REQUEST_WITHDRAWN;
      case LEGALLY_PERMITTED -> null;
    };
    if (action != null) {
      api.logSystemAction(action, CONSENT_REQUEST, consentRequest.getId(), SystemActorEnum.CONSENT_REQUEST_STATE_SYNC);
    }
  }

  public void logConsentRequestTermination(UUID entityId) {
    api.logSystemAction(
        ActionEnum.CONSENT_REQUEST_TERMINATED,
        EntityTypeEnum.CONSENT_REQUEST,
        entityId,
        SystemActorEnum.CONSENT_REQUEST_CLEANUP_JOB
    );
  }

  public void logDataRequestSubmitted(UUID entityId) {
    api.logUserAction(DATA_REQUEST_SUBMITTED, DATA_REQUEST, entityId);
  }

  public void logDataRequestRejected(UUID entityId) {
    api.logUserAction(DATA_REQUEST_REJECTED, DATA_REQUEST, entityId);
  }

  public void logDataRequestApproved(UUID entityId) {
    api.logUserAction(DATA_REQUEST_APPROVED, DATA_REQUEST, entityId);
  }

  public void logDataRequestWithdrawn(UUID entityId) {
    api.logUserAction(DATA_REQUEST_WITHDRAWN, DATA_REQUEST, entityId);
  }

  public void logDataRequestActivated(UUID entityId) {
    api.logUserAction(DATA_REQUEST_ACTIVATED, DATA_REQUEST, entityId);
  }

  public void logDataRequestPaused(UUID entityId) {
    api.logUserAction(DATA_REQUEST_PAUSED, DATA_REQUEST, entityId);
  }

  public void logDataRequestReactivated(UUID entityId) {
    api.logUserAction(DATA_REQUEST_REACTIVATED, DATA_REQUEST, entityId);
  }

  public void logDataRequestTerminationPeriodStarted(DataRequestEntity dataRequest) {
    api.logUserAction(DATA_REQUEST_TERMINATION_PERIOD_STARTED, DATA_REQUEST, dataRequest.getId());
  }

  public void logDataRequestTerminated(UUID entityId) {
    api.logSystemAction(DATA_REQUEST_TERMINATED, DATA_REQUEST, entityId, SystemActorEnum.DATA_REQUEST_TERMINATION_JOB);
  }

  public void logContractRevisionSigned(UUID contractRevisionId, SignatureSlotCodeEnum signatureSlotCodeEnum) {
    ActionEnum action = switch (signatureSlotCodeEnum) {
      case DATA_CONSUMER_01 -> CONTRACT_FIRST_CONSUMER_SLOT_SIGNED;
      case DATA_CONSUMER_02 -> CONTRACT_SECOND_CONSUMER_SLOT_SIGNED;
      case DATA_PROVIDER_01 -> CONTRACT_FIRST_PROVIDER_SLOT_SIGNED;
      case DATA_PROVIDER_02 -> CONTRACT_SECOND_PROVIDER_SLOT_SIGNED;
    };

    api.logUserAction(action, CONTRACT_REVISION, contractRevisionId);
  }

  public void logCollectiveSignatureSet(UUID dataRequestId) {
    api.logSystemAction(
        DATA_REQUEST_COLLECTIVE_SIGNATURE_SET_FOR_CONSUMER,
        DATA_REQUEST,
        dataRequestId,
        SystemActorEnum.DATA_REQUEST_STATE_TRANSITION
    );

    api.logSystemAction(
        DATA_REQUEST_COLLECTIVE_SIGNATURE_SET_FOR_PROVIDER,
        DATA_REQUEST,
        dataRequestId,
        SystemActorEnum.DATA_REQUEST_STATE_TRANSITION
    );
  }

  public void logSignatureTypeChosen(
      UUID dataRequestId,
      SignatureTypeEnum signatureType,
      DataRequestEntity.DataRequestStateEnum requiredState
  ) {

    boolean isConsumer = requiredState == TO_BE_SIGNED_BY_CONSUMER;

    ActionEnum action = switch (signatureType) {
      case INDIVIDUAL_SIGNATURE -> isConsumer
          ? CONTRACT_INDIVIDUAL_SIGNATURE_FOR_CONSUMER_CHOSEN
          : CONTRACT_INDIVIDUAL_SIGNATURE_FOR_PROVIDER_CHOSEN;

      case COLLECTIVE_SIGNATURE -> isConsumer
          ? CONTRACT_COLLECTIVE_SIGNATURE_FOR_CONSUMER_CHOSEN
          : CONTRACT_COLLECTIVE_SIGNATURE_FOR_PROVIDER_CHOSEN;
    };

    api.logUserAction(action, DATA_REQUEST, dataRequestId);
  }

  public void logDataRequestReleasedByConsumer(UUID dataRequestId) {
    api.logUserAction(DATA_REQUEST_RELEASED_BY_CONSUMER, DATA_REQUEST, dataRequestId);
  }

  public void logDataRequestReleasedByProvider(UUID dataRequestId) {
    api.logUserAction(DATA_REQUEST_RELEASED_BY_PROVIDER, DATA_REQUEST, dataRequestId);
  }

  public void logContractPdfElectronicallySigned(UUID contractRevisionId) {
    api.logUserAction(CONTRACT_PDF_ELECTRONICALLY_SIGNED, CONTRACT_REVISION, contractRevisionId);
  }
}
