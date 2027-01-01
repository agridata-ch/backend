package ch.agridata.agreement.service;

import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.DECLINED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.GRANTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.LEGALLY_PERMITTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.OPENED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.WITHDRAWN;

import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import ch.agridata.common.exceptions.TechnicalException;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;

/**
 * Keeps the UID consent request in sync with its active BUR consent requests.
 *
 * @CommentLastReviewed 2026-12-14
 */
@ApplicationScoped
@RequiredArgsConstructor
public class ConsentRequestSyncService {

  private final ConsentRequestRepository consentRequestRepository;
  private final AuditingService auditingService;

  /**
   * Derives the state of the UID consent request from its active BUR consent requests.
   *
   * @return the previous state of the UID consent request if the sync changed it, otherwise empty
   */
  public Optional<ConsentRequestEntity.StateEnum> syncUidConsentRequestStateWithBurConsentRequests(UUID dataRequestId, String uid) {
    var uidConsentRequest = consentRequestRepository.findAndLockUidBasedByDataRequestIdAndDataProducerUid(dataRequestId, uid)
        .orElseThrow(
            () -> new TechnicalException("no uid consent request found for dataRequestId=" + dataRequestId + " and uid=" + uid)
        );

    var burConsentRequests = consentRequestRepository.findActiveByDataRequestIdAndDataProducerUid(dataRequestId, uid)
        .stream()
        .filter(ConsentRequestEntity::isBurConsentRequest)
        .toList();

    if (burConsentRequests.isEmpty()) {
      return Optional.empty();
    }

    var uidTargetState = determineUidTargetState(burConsentRequests);
    var previousState = uidConsentRequest.getStateCode();
    if (!previousState.equals(uidTargetState)) {
      uidConsentRequest.setStateCode(uidTargetState);
      auditingService.logConsentRequestStateSynced(uidConsentRequest);
      return Optional.of(previousState);
    }
    return Optional.empty();
  }

  private ConsentRequestEntity.StateEnum determineUidTargetState(List<ConsentRequestEntity> burConsentRequests) {
    Set<ConsentRequestEntity.StateEnum> burStates = burConsentRequests.stream()
        .map(ConsentRequestEntity::getStateCode)
        .collect(Collectors.toSet());

    if (burStates.equals(Set.of(WITHDRAWN))) {
      return WITHDRAWN;
    }
    if (burStates.contains(LEGALLY_PERMITTED)) {
      return LEGALLY_PERMITTED;
    }
    if (burStates.contains(GRANTED)) {
      return GRANTED;
    }
    if (burStates.contains(DECLINED)) {
      return DECLINED;
    }
    return OPENED;
  }
}
