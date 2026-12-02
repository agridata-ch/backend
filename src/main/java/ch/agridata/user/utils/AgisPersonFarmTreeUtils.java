package ch.agridata.user.utils;

import ch.agridata.agis.dto.AgisAddressType;
import ch.agridata.agis.dto.AgisContactType;
import ch.agridata.agis.dto.AgisFarmChildRelations;
import ch.agridata.agis.dto.AgisFarmParentRelations;
import ch.agridata.agis.dto.AgisFarmToPersonRelations;
import ch.agridata.agis.dto.AgisFarmType;
import ch.agridata.agis.dto.AgisKtIdBRelationType;
import ch.agridata.agis.dto.AgisKtIdPRelationType;
import ch.agridata.agis.dto.AgisMailAddressType;
import ch.agridata.agis.dto.AgisPersonFarmResponseType;
import ch.agridata.agis.dto.AgisPersonFarmTreeType;
import ch.agridata.agis.dto.AgisPersonToFarmRelations;
import ch.agridata.agis.dto.AgisPersonType;
import ch.agridata.agis.dto.AgisRelevantFarms;
import ch.agridata.agis.dto.AgisRelevantPersons;
import ch.agridata.common.exceptions.ExternalWebServiceException;
import ch.agridata.user.dto.BurParentLinkDto;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Utils for navigating {@link AgisPersonFarmTreeType} and {@link AgisFarmType}
 *
 * @CommentLastReviewed 2026-12-02
 */
public class AgisPersonFarmTreeUtils {

  private AgisPersonFarmTreeUtils() {
  }

  public static Map<String, AgisFarmType> indexFarmsByBer(List<AgisFarmType> farms) {
    var farmsByBer = new LinkedHashMap<String, AgisFarmType>();
    farms.forEach(farm -> {
      if (farm.getBer() != null) {
        farmsByBer.putIfAbsent(farm.getBer(), farm);
      }
    });
    return farmsByBer;
  }

  /**
   * Indexes the parent farm per child BUR. AGIS expresses the same parent-child edge in two ways, either as a parent relation on the child
   * or as a child relation on the parent, so both directions are collected here.
   */
  public static Map<String, BurParentLinkDto> indexParentsByChildBer(List<AgisFarmType> farms) {
    var parentByChildBer = new HashMap<String, BurParentLinkDto>();
    farms.forEach(farm -> {
      getFarmParentRelations(farm).forEach(relation -> putParentLink(parentByChildBer, farm.getBer(), relation.getBer(), relation));
      getFarmChildRelations(farm).forEach(relation -> putParentLink(parentByChildBer, relation.getBer(), farm.getBer(), relation));
    });
    return parentByChildBer;
  }

  private static void putParentLink(
      Map<String, BurParentLinkDto> parentByChildBer, String childBer, String parentBer,
      AgisKtIdBRelationType relation
  ) {
    if (childBer != null && parentBer != null && relation.getValidSince() != null) {
      parentByChildBer.put(childBer, new BurParentLinkDto(parentBer, relation.getValidSince().toLocalDateTime()));
    }
  }

  public static Map<String, LocalDateTime> indexPersonToFarmValidSince(List<AgisPersonType> persons) {
    var validSinceByBer = new HashMap<String, LocalDateTime>();

    persons.stream()
        .map(AgisPersonType::getPersonToFarmRelations)
        .filter(Objects::nonNull)
        .map(AgisPersonToFarmRelations::getPersonToFarmRelation)
        .filter(Objects::nonNull)
        .flatMap(List::stream)
        .forEach(relation -> {
          if (relation.getBer() != null && relation.getValidSince() != null) {
            validSinceByBer.putIfAbsent(relation.getBer(), relation.getValidSince().toLocalDateTime());
          }
        });

    return validSinceByBer;
  }

  /**
   * Matches farm-to-person relations by UID or by one of the person's KT_ID_P. A person registered in several cantons has one KT_ID_P per
   * canton, all sharing the same UID.
   */
  public static Optional<LocalDateTime> getFarmToPersonRelationValidSince(AgisFarmType farm, String uid, Set<String> ktIdPs) {
    return AgisPersonFarmTreeUtils.getFarmToPersonRelations(farm).stream()
        .filter(relation -> uid.equals(relation.getUid()) || relation.getKtIdP() != null && ktIdPs.contains(relation.getKtIdP()))
        .map(AgisKtIdPRelationType::getValidSince)
        .filter(Objects::nonNull)
        .map(OffsetDateTime::toLocalDateTime)
        .findFirst();
  }

  public static List<AgisFarmType> getRelevantFarms(AgisPersonFarmTreeType personFarmTree) {
    return Optional.ofNullable(personFarmTree.getRelevantFarms())
        .map(AgisRelevantFarms::getFarm)
        .orElseGet(List::of);
  }

  private static List<AgisKtIdPRelationType> getFarmToPersonRelations(AgisFarmType farm) {
    return Optional.ofNullable(farm.getFarmToPersonRelations())
        .map(AgisFarmToPersonRelations::getFarmToPersonRelation)
        .orElseGet(List::of);
  }

  private static List<AgisKtIdBRelationType> getFarmParentRelations(AgisFarmType farm) {
    return Optional.ofNullable(farm.getFarmParentRelations())
        .map(AgisFarmParentRelations::getFarmParentRelation)
        .orElseGet(List::of);
  }

  private static List<AgisKtIdBRelationType> getFarmChildRelations(AgisFarmType farm) {
    return Optional.ofNullable(farm.getFarmChildRelations())
        .map(AgisFarmChildRelations::getFarmChildRelation)
        .orElseGet(List::of);
  }

  /**
   * Returns the relevant persons of a tree fetched by UID. A person registered in several cantons is delivered once per canton, each with
   * its own KT_ID_P but the same UID. AGIS sometimes omits the UID on the person object, so persons without UID are accepted as well.
   */
  public static List<AgisPersonType> findRelevantPersonsByUid(AgisPersonFarmTreeType personFarmTree, String uid) {
    return Optional.ofNullable(personFarmTree.getRelevantPersons())
        .map(AgisRelevantPersons::getPerson)
        .stream()
        .flatMap(List::stream)
        .filter(p -> p.getUid() == null || p.getUid().equals(uid))
        .toList();
  }

  public static Optional<AgisPersonType> findRelevantPersonByUid(AgisPersonFarmTreeType personFarmTree, String uid) {
    return findRelevantPersonsByUid(personFarmTree, uid).stream().findFirst();
  }

  public static AgisPersonFarmTreeType getPersonFarmTree(AgisPersonFarmResponseType response) {
    return Optional.ofNullable(response)
        .map(AgisPersonFarmResponseType::getPersonFarmTree)
        .orElseThrow(() -> new ExternalWebServiceException("invalid response from AGIS: no personFarmTree found", null));
  }

  public static Optional<AgisMailAddressType> getPostalAddress(AgisPersonType person) {
    return Optional.ofNullable(person.getContact())
        .map(AgisContactType::getAddress)
        .map(AgisAddressType::getPostalAddress);
  }
}
