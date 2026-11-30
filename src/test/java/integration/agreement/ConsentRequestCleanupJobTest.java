package integration.agreement;

import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_DECLINED;
import static ch.agridata.auditing.api.ActionEnum.CONSENT_REQUEST_TERMINATED;
import static ch.agridata.auditing.api.EntityTypeEnum.CONSENT_REQUEST;
import static ch.agridata.auditing.persistence.AuditLogEntity.ActorTypeEnum.SYSTEM;
import static ch.agridata.common.security.SystemActorEnum.CONSENT_REQUEST_CLEANUP_JOB;
import static integration.testutils.TestDataIdentifiers.ConsentRequest.EN31_CHE101000001;
import static org.assertj.core.api.Assertions.assertThat;

import ch.agridata.agreement.job.ConsentRequestCleanupJob;
import ch.agridata.auditing.persistence.AuditLogEntity;
import integration.auditing.utils.AuditLogTestUtils;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class ConsentRequestCleanupJobTest {

  private final ConsentRequestCleanupJob consentRequestCleanupJob;
  private final EntityManager em;
  private final AuditLogTestUtils auditLogTestUtils;

  @Test
  void whenCleanupRuns_thenArchivesMatchingRowsAndWritesAuditLogs() {
    var dateTimeBeforeTermination = LocalDateTime.now();

    consentRequestCleanupJob.run();

    List<Object[]> rows = em.createNativeQuery("""
            SELECT id, uid_bur_relation_until, modified_at, modified_by
            FROM consent_request
            WHERE data_producer_bur IN ('A99910002', 'A99910003')
            ORDER BY id
            """)
        .getResultList();

    assertThat(rows)
        .hasSize(5)
        .allSatisfy(row -> {
          assertThat(row[0]).isInstanceOf(UUID.class);
          assertThat(((LocalDateTime) row[1]).isAfter(dateTimeBeforeTermination));
          assertThat(((LocalDateTime) row[2]).isEqual((LocalDateTime) row[1]));
          assertThat(row[3].equals(CONSENT_REQUEST_CLEANUP_JOB.getUserId()));
        });

    List<UUID> affectedIds = rows.stream()
        .map(row -> (UUID) row[0])
        .toList();

    var latestLogs = List.of(
        auditLogTestUtils.getLatestAuditLogEntry(),
        auditLogTestUtils.getLatestAuditLogEntry(1),
        auditLogTestUtils.getLatestAuditLogEntry(2),
        auditLogTestUtils.getLatestAuditLogEntry(3),
        auditLogTestUtils.getLatestAuditLogEntry(4),
        auditLogTestUtils.getLatestAuditLogEntry(5)
    );
    assertThat(latestLogs).doesNotContainNull();
    assertThat(auditLogTestUtils.getLatestAuditLogEntry(6)).isNull();
    assertThat(latestLogs.stream().map(AuditLogEntity::getRequestId).distinct()).hasSize(1);

    var terminationLogs = latestLogs.stream()
        .filter(log -> CONSENT_REQUEST_TERMINATED.name().equals(log.getActionCode()))
        .toList();
    assertThat(terminationLogs).allSatisfy(this::assertTerminationAuditEntry);
    assertThat(terminationLogs.stream()
        .map(AuditLogEntity::getEntityId)
        .toList())
        .containsExactlyInAnyOrderElementsOf(affectedIds);

    // EN31: only the DECLINED BUR A99910004 of CHE101000001 stays active, so its UID consent request follows it
    assertThat(latestLogs)
        .filteredOn(log -> !CONSENT_REQUEST_TERMINATED.name().equals(log.getActionCode()))
        .singleElement()
        .satisfies(log -> {
          assertThat(log.getEntityId()).isEqualTo(EN31_CHE101000001.uuid());
          assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_DECLINED.name());
        });
  }

  private void assertTerminationAuditEntry(AuditLogEntity log) {
    assertThat(log.getEntityTypeCode()).isEqualTo(CONSENT_REQUEST.name());
    assertThat(log.getActionCode()).isEqualTo(CONSENT_REQUEST_TERMINATED.name());
    assertThat(log.getRequestId()).isNotBlank();
    assertThat(log.getActorId()).isEqualTo(CONSENT_REQUEST_CLEANUP_JOB.getLoggingActorId());
    assertThat(log.getActorTypeCode()).isEqualTo(SYSTEM);
  }
}
