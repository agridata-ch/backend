package ch.agridata.agreement.persistence;

import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.GRANTED;
import static ch.agridata.agreement.persistence.ConsentRequestEntity.StateEnum.LEGALLY_PERMITTED;

import ch.agridata.common.dto.PageResponseDto;
import ch.agridata.common.dto.ResourceQueryDto;
import ch.agridata.common.persistence.BaseSearchRepository;
import ch.agridata.common.persistence.SearchField;
import ch.agridata.common.persistence.SearchSpec;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;

/**
 * Read-only queries over {@link ConsentRequestFundamentalViewEntity}, a lightweight projection that avoids the eager
 * data-request fetch of {@link ConsentRequestEntity}. Covers the performant consent lookups used by the data-transfer
 * flow ({@code findGranted…}), the paged/sortable/searchable consent listing exposed to clients
 * ({@link #findByDataRequestIdAndLastModifiedFrom}), and the per-state consent counts grouped by UID- vs. BUR-based
 * relations ({@code count…GroupedByState}).
 *
 * @CommentLastReviewed 2026-09-21
 */

@ApplicationScoped
@RequiredArgsConstructor
@SuppressWarnings("java:S1192") // "stateCode" map keys kept as literals per PR review, not the STATE_CODE constant
public class ConsentRequestFundamentalViewRepository extends BaseSearchRepository<ConsentRequestFundamentalViewEntity, UUID> {

  private static final String STATE_CODE = "stateCode";
  private static final String DATA_PRODUCER_UID = "dataProducerUid";
  private static final String DATA_PRODUCER_BUR = "dataProducerBur";

  public List<ConsentRequestFundamentalViewEntity> findGrantedByDataRequestIdsAndDataProducerBurs(
      List<UUID> dataRequestIds, List<String> dataProducerBurs) {
    return find(
        "dataRequestId IN :dataRequestIds and dataProducerBur IN :dataProducerBurs and stateCode IN :stateCodes",
        Map.of(
            "dataRequestIds", dataRequestIds,
            "dataProducerBurs", dataProducerBurs,
            "stateCodes", List.of(GRANTED, LEGALLY_PERMITTED)
        )
    ).list();
  }

  public List<ConsentRequestFundamentalViewEntity> findGrantedUidBasedByDataRequestIdsAndDataProducerUids(
      List<UUID> dataRequestIds, List<String> dataProducerUids) {
    return find(
        // Only the UID consent request decides, as BUR consent requests keep GRANTED even after their UID-BUR relation ended
        "dataRequestId IN :dataRequestIds and dataProducerUid IN :dataProducerUids and dataProducerBur is null "
            + "and stateCode IN :stateCodes",
        Map.of(
            "dataRequestIds", dataRequestIds,
            "dataProducerUids", dataProducerUids,
            "stateCodes", List.of(GRANTED, LEGALLY_PERMITTED)
        )
    ).list();
  }

  public List<ConsentRequestFundamentalViewEntity> findByDataRequestIdAndDataProducerUid(UUID dataRequestId, String dataProducerUid) {
    return find(
        "dataRequestId = :dataRequestId and dataProducerUid = :dataProducerUid and uidBurRelationUntil is null",
        Map.of(
            "dataRequestId", dataRequestId,
            DATA_PRODUCER_UID, dataProducerUid
        )
    ).list();
  }

  public PageResponseDto<ConsentRequestFundamentalViewEntity> findByDataRequestIdAndLastModifiedFrom(
      ResourceQueryDto resourceQueryDto,
      UUID dataRequestId,
      LocalDateTime lastModifiedFrom,
      boolean onlyCurrentUidBurRelations
  ) {
    var baseWhere = "dataRequestId = :dataRequestId AND modifiedAt >= :lastModifiedFrom";
    if (onlyCurrentUidBurRelations) {
      baseWhere += " AND uidBurRelationUntil IS NULL";
    }
    return findPage(
        resourceQueryDto,
        SearchSpec.builder()
            .baseWhere(baseWhere)
            .baseParams(Map.of("dataRequestId", dataRequestId, "lastModifiedFrom", lastModifiedFrom))
            .sortableFields(Map.of(
                "lastModifiedDateTime", SearchField.simple("modifiedAt"),
                STATE_CODE, SearchField.simple(STATE_CODE),
                DATA_PRODUCER_UID, SearchField.simple(DATA_PRODUCER_UID),
                DATA_PRODUCER_BUR, SearchField.simple(DATA_PRODUCER_BUR)
            ))
            .searchableFields(List.of(
                SearchField.simple(DATA_PRODUCER_UID),
                SearchField.simple(DATA_PRODUCER_BUR)
            ))
            .build()
    );
  }

  public Map<ConsentRequestEntity.StateEnum, Long> countUidBasedByDataRequestIdGroupedByState(UUID dataRequestId) {
    return countByDataRequestIdGroupedByState(dataRequestId, false);
  }

  public Map<ConsentRequestEntity.StateEnum, Long> countBurBasedByDataRequestIdGroupedByState(UUID dataRequestId) {
    return countByDataRequestIdGroupedByState(dataRequestId, true);
  }

  private Map<ConsentRequestEntity.StateEnum, Long> countByDataRequestIdGroupedByState(UUID dataRequestId, boolean burBased) {
    List<Object[]> rows = getEntityManager().createQuery(
            "SELECT c.stateCode, COUNT(c) FROM ConsentRequestFundamentalViewEntity c "
                + "WHERE c.dataRequestId = :dataRequestId "
                + "AND c.uidBurRelationUntil IS NULL "
                + "AND (CASE WHEN c.dataProducerBur IS NULL THEN false ELSE true END) = :burBased "
                + "GROUP BY c.stateCode",
            Object[].class
        )
        .setParameter("dataRequestId", dataRequestId)
        .setParameter("burBased", burBased)
        .getResultList();

    return rows.stream().collect(Collectors.toMap(row -> (ConsentRequestEntity.StateEnum) row[0], row -> (Long) row[1]));
  }
}
