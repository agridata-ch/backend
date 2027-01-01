package ch.agridata.agreement.service;

import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import io.quarkus.narayana.jta.QuarkusTransaction;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Coordinates termination of obsolete consent request BUR–UID relationships.
 *
 * <p>This service determines which consent requests must have their BUR–UID
 * relation terminated based on two independent sources:
 * <ul>
 *   <li>Changed farm ownerships, where the stored BUR–UID pairing no longer
 *       matches the current AGIS ownership.</li>
 *   <li>Deleted farms, where the associated BUR no longer exists.</li>
 * </ul>
 *
 * <p>Termination is performed by delegating to repository methods
 * that update the persistence layer and return the affected records. The
 * service ensures that:
 * <ul>
 *   <li>Duplicate consent request identifiers are removed before termination.</li>
 *   <li>Termination timestamps are generated consistently using the injected {@link Clock}.</li>
 *   <li>The operation is idempotent, as only active BUR–UID relations
 *       (i.e. those without a termination timestamp) are affected.</li>
 * </ul>
 *
 * <p>For auditability and operational transparency, the service logs each
 * terminated consent request together with its BUR–UID pair.
 *
 * <p>The consent requests of each producer of a data request are terminated, audited and synced with
 * their UID consent request in their own transaction, so that a failure for one producer does not keep
 * the consent requests of the others active. They are grouped by producer so that the UID consent
 * request is synced once, after all its terminated BUR consent requests. If anything fails for a producer,
 * all its consent requests stay unchanged and are picked up again by a later run whose window covers their
 * AGIS mutation. If any consent request failed, the run ends with an exception after all others were
 * processed, so that it is not reported as successful.
 *
 * @CommentLastReviewed 2026-12-22
 */

@ApplicationScoped
@RequiredArgsConstructor
@Slf4j
public class ConsentRequestTerminator {

  private final ConsentRequestRepository consentRequestRepository;
  private final Clock clock;
  private final AuditingService auditingService;
  private final ConsentRequestSyncService consentRequestSyncService;

  public long terminateFor(
      List<ConsentRequestRepository.BurUidPair> ownerships,
      List<String> deletedBurs,
      int batchSize
  ) {
    List<UUID> allIds = QuarkusTransaction.requiringNew().call(
        () -> Stream.concat(
                consentRequestRepository.findIdsToTerminateByChangedFarmOwnerships(ownerships).stream(),
                consentRequestRepository.findIdsToTerminateByDataProducerBurs(deletedBurs, batchSize).stream()
            )
            .distinct()
            .toList()
    );

    if (allIds.isEmpty()) {
      return 0;
    }

    var idsByProducer = QuarkusTransaction.requiringNew().call(() -> groupIdsByProducer(allIds, batchSize));
    LocalDateTime terminatedAt = LocalDateTime.now(clock);

    long terminatedCount = 0;
    long failedCount = 0;
    for (var entry : idsByProducer.entrySet()) {
      try {
        var terminated = QuarkusTransaction.requiringNew().call(
            () -> terminateConsentRequestsOfProducer(entry.getKey(), entry.getValue(), batchSize, terminatedAt)
        );
        terminatedCount += terminated.size();
        terminated.forEach(
            t -> log.info("terminated consent request id={} bur={} uid={}", t.getId(), t.getDataProducerBur(), t.getDataProducerUid())
        );
      } catch (RuntimeException e) {
        failedCount += entry.getValue().size();
        log.error(
            "failed to terminate consent requests ids={} of data request id={}", entry.getValue(), entry.getKey().dataRequestId(), e
        );
      }
    }

    if (failedCount > 0) {
      throw new IllegalStateException(
          "failed to terminate %d of %d consent requests, %d terminated".formatted(failedCount, allIds.size(), terminatedCount)
      );
    }

    return terminatedCount;
  }

  private Map<ProducerOfDataRequest, List<UUID>> groupIdsByProducer(List<UUID> ids, int batchSize) {
    var idsByProducer = new LinkedHashMap<ProducerOfDataRequest, List<UUID>>();
    for (int from = 0; from < ids.size(); from += batchSize) {
      consentRequestRepository.find("id in ?1", ids.subList(from, Math.min(from + batchSize, ids.size()))).list()
          .forEach(consentRequest -> idsByProducer
              .computeIfAbsent(
                  new ProducerOfDataRequest(consentRequest.getDataRequest().getId(), consentRequest.getDataProducerUid()),
                  producer -> new ArrayList<>()
              )
              .add(consentRequest.getId()));
    }
    return idsByProducer;
  }

  /**
   * Terminates all given consent requests before syncing the UID consent request once, so that the sync only sees the BUR consent
   * requests that stay active.
   */
  private List<ConsentRequestEntity> terminateConsentRequestsOfProducer(
      ProducerOfDataRequest producer,
      List<UUID> ids,
      int batchSize,
      LocalDateTime terminatedAt
  ) {
    var terminated = consentRequestRepository.terminateByIdsReturningPairs(ids, batchSize, terminatedAt);
    if (terminated.isEmpty()) {
      return terminated;
    }

    terminated.forEach(t -> auditingService.logConsentRequestTermination(t.getId()));
    consentRequestSyncService.syncUidConsentRequestStateWithBurConsentRequests(producer.dataRequestId(), producer.dataProducerUid());

    return terminated;
  }

  private record ProducerOfDataRequest(UUID dataRequestId, String dataProducerUid) {

  }
}
