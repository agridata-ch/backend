package ch.agridata.agreement.service;

import static ch.agridata.common.utils.AuthenticationUtil.ADMIN_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.CONSUMER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PRODUCER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PROVIDER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.SUPPORT_ROLE;

import ch.agridata.agreement.dto.ConsentRequestConsumerViewV2Dto;
import ch.agridata.agreement.dto.ConsentRequestFundamentalViewDto;
import ch.agridata.agreement.dto.ConsentRequestProducerViewDto;
import ch.agridata.agreement.dto.ConsentRequestStateEnum;
import ch.agridata.agreement.dto.ConsentRequestStatusSummaryDto;
import ch.agridata.agreement.mapper.ConsentRequestMapper;
import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestFundamentalViewRepository;
import ch.agridata.agreement.persistence.ConsentRequestRepository;
import ch.agridata.agreement.persistence.DataRequestRepository;
import ch.agridata.common.dto.PageResponseDto;
import ch.agridata.common.dto.ResourceQueryDto;
import ch.agridata.common.security.AgridataSecurityIdentity;
import ch.agridata.user.api.UserApi;
import ch.agridata.user.dto.UidDto;
import jakarta.annotation.Nullable;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.NotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * Provides read access to consent request information for different roles
 *
 * @CommentLastReviewed 2026-02-26
 */

@ApplicationScoped
@RequiredArgsConstructor
public class ConsentRequestQueryService {

  private final ConsentRequestRepository consentRequestRepository;
  private final ConsentRequestFundamentalViewRepository consentRequestFundamentalViewRepository;
  private final ConsentRequestMapper consentRequestMapper;
  private final AgridataSecurityIdentity identity;
  private final UserApi userApi;
  private final DataRequestRepository dataRequestRepository;
  private final DataRequestQueryService dataRequestQueryService;
  private final DataRequestEnrichmentService dataRequestEnrichmentService;

  @RolesAllowed({PRODUCER_ROLE, SUPPORT_ROLE})
  public List<ConsentRequestProducerViewDto> getConsentRequestsAsCurrentDataProducer(@Nullable String dataProducerUid) {
    var uids =
        userApi.getAuthorizedUids(identity.getKtIdpOrImpersonatedKtIdP(), identity.getAgateLoginIdOrImpersonatedAgateLoginId()).stream()
            .map(UidDto::uid)
            .filter(uid -> dataProducerUid == null || uid.equals(dataProducerUid))
            .toList();
    var consentRequestEntities = consentRequestRepository.findUidBasedNotWithdrawnByDataProducerUids(uids);
    return consentRequestEntities.stream()
        .map(this::toConsentRequestProducerViewDto)
        .toList();
  }

  @RolesAllowed({PRODUCER_ROLE, SUPPORT_ROLE})
  public ConsentRequestProducerViewDto getConsentRequest(@NotNull UUID id) {
    var uids =
        userApi.getAuthorizedUids(identity.getKtIdpOrImpersonatedKtIdP(), identity.getAgateLoginIdOrImpersonatedAgateLoginId()).stream()
            .map(UidDto::uid)
            .toList();
    return consentRequestRepository.findUidBasedNotWithdrawnByDataProducerUids(uids).stream()
        .filter(consentRequests -> consentRequests.getId().equals(id))
        .map(this::toConsentRequestProducerViewDto)
        .findFirst()
        .orElseThrow(() -> new NotFoundException("Consent request with id " + id + " not found for current data producer"));
  }

  @RolesAllowed(ADMIN_ROLE)
  public List<ConsentRequestConsumerViewV2Dto> getConsentRequestsOfDataRequestAndProducer(
      UUID dataRequestId,
      String ktIdP,
      String producerAgateLoginId
  ) {
    var authorizedUids = userApi.getAuthorizedUids(ktIdP, producerAgateLoginId);
    var existingConsentRequests = consentRequestRepository.findUidBasedByDataRequestIdAndDataProducerUids(
        dataRequestId,
        authorizedUids.stream().map(UidDto::uid).toList()
    );

    return merge(existingConsentRequests, authorizedUids);
  }

  @RolesAllowed(CONSUMER_ROLE)
  public List<ConsentRequestConsumerViewV2Dto> getConsentRequestsOfDataRequestOfCurrentConsumerAndProducer(
      UUID dataRequestId,
      String ktIdP,
      String producerAgateLoginId
  ) {
    var dataRequest = dataRequestRepository.findByIdAndDataConsumerUid(
        dataRequestId,
        identity.getUidOrElseThrow()
    );

    if (dataRequest.isEmpty()) {
      return new ArrayList<>();
    }

    var authorizedUids = userApi.getAuthorizedUids(ktIdP, producerAgateLoginId);
    var existingConsentRequests = consentRequestRepository.findUidBasedByDataRequestIdAndDataProducerUids(
        dataRequestId,
        authorizedUids.stream().map(UidDto::uid).toList()
    );

    return merge(existingConsentRequests, authorizedUids);
  }

  @RolesAllowed(CONSUMER_ROLE)
  public List<String> getGrantedConsentRequestUidsForProductOfCurrentConsumerSince(UUID productId, LocalDateTime since) {
    var dataConsumerUid = identity.getUidOrElseThrow();

    return consentRequestRepository.findGrantedUidBasedUidsForProductOfConsumerSince(productId, dataConsumerUid, since);
  }

  @RolesAllowed(PROVIDER_ROLE)
  public PageResponseDto<ConsentRequestFundamentalViewDto> getConsentRequestsOfDataRequestAndCurrentProviderAndLastModifiedFrom(
      ResourceQueryDto resourceQueryDto,
      UUID dataRequestId,
      LocalDateTime lastModifiedFrom
  ) {
    if (!dataRequestQueryService.isAssignedToCurrentProvider(dataRequestId)) {
      throw new NotFoundException(dataRequestId.toString());
    }
    var pagedEntities = consentRequestFundamentalViewRepository.findByDataRequestIdAndLastModifiedFrom(
        resourceQueryDto,
        dataRequestId,
        lastModifiedFrom,
        false // Special case for Identitas because they sync consent-requests for data products, which are delivered through them
    );

    return consentRequestMapper.toPagedConsentRequestFundamentalViewDto(pagedEntities);
  }

  @RolesAllowed(CONSUMER_ROLE)
  public PageResponseDto<ConsentRequestFundamentalViewDto> getConsentRequestsOfDataRequestOfCurrentConsumerAndLastModifiedFrom(
      ResourceQueryDto resourceQueryDto,
      UUID dataRequestId,
      LocalDateTime lastModifiedFrom
  ) {
    if (dataRequestRepository.findByIdAndDataConsumerUid(dataRequestId, identity.getUidOrElseThrow()).isEmpty()) {
      throw new NotFoundException(dataRequestId.toString());
    }
    var pagedEntities = consentRequestFundamentalViewRepository.findByDataRequestIdAndLastModifiedFrom(
        resourceQueryDto,
        dataRequestId,
        lastModifiedFrom,
        true
    );

    return consentRequestMapper.toPagedConsentRequestFundamentalViewDto(pagedEntities);
  }

  @RolesAllowed(CONSUMER_ROLE)
  public List<ConsentRequestFundamentalViewDto> getConsentRequestsOfDataRequestOfCurrentConsumerAndProducerUid(
      UUID dataRequestId,
      String dataProducerUid
  ) {
    if (dataRequestRepository.findByIdAndDataConsumerUid(dataRequestId, identity.getUidOrElseThrow()).isEmpty()) {
      throw new NotFoundException(dataRequestId.toString());
    }
    return consentRequestFundamentalViewRepository.findByDataRequestIdAndDataProducerUid(dataRequestId, dataProducerUid).stream()
        .map(consentRequestMapper::toConsentRequestFundamentalViewDto)
        .toList();
  }

  public List<ConsentRequestFundamentalViewDto> getGrantedUidBasedConsentRequestsOfDataRequestsAndProducersUids(
      List<UUID> dataRequestIds,
      List<String> producerUids
  ) {
    return consentRequestFundamentalViewRepository.findGrantedUidBasedByDataRequestIdsAndDataProducerUids(dataRequestIds, producerUids)
        .stream()
        .map(consentRequestMapper::toConsentRequestFundamentalViewDto)
        .toList();
  }

  public List<ConsentRequestFundamentalViewDto> getGrantedConsentRequestsOfDataRequestsAndProducersBurs(
      List<UUID> dataRequestIds,
      List<String> producerBurs
  ) {
    return consentRequestFundamentalViewRepository.findGrantedByDataRequestIdsAndDataProducerBurs(dataRequestIds, producerBurs).stream()
        .map(consentRequestMapper::toConsentRequestFundamentalViewDto)
        .toList();
  }

  @RolesAllowed(CONSUMER_ROLE)
  public ConsentRequestStatusSummaryDto getConsentRequestStatusSummaryOfDataRequestOfCurrentConsumer(UUID dataRequestId) {
    if (dataRequestRepository.findByIdAndDataConsumerUid(dataRequestId, identity.getUidOrElseThrow()).isEmpty()) {
      throw new NotFoundException(dataRequestId.toString());
    }
    var uidCounts = consentRequestFundamentalViewRepository.countUidBasedByDataRequestIdGroupedByState(dataRequestId);
    var burCounts = consentRequestFundamentalViewRepository.countBurBasedByDataRequestIdGroupedByState(dataRequestId);

    return ConsentRequestStatusSummaryDto.builder()
        .uid(toStateCountsDto(uidCounts))
        .bur(burCounts.isEmpty() ? null : toStateCountsDto(burCounts))
        .build();
  }

  private @NonNull ConsentRequestStatusSummaryDto.StateCountsDto toStateCountsDto(Map<ConsentRequestEntity.StateEnum, Long> counts) {
    return new ConsentRequestStatusSummaryDto.StateCountsDto(
        sumStates(counts, ConsentRequestEntity.StateEnum.values()),
        sumStates(counts, ConsentRequestEntity.StateEnum.OPENED),
        sumStates(counts, ConsentRequestEntity.StateEnum.GRANTED, ConsentRequestEntity.StateEnum.LEGALLY_PERMITTED),
        sumStates(counts, ConsentRequestEntity.StateEnum.DECLINED),
        sumStates(counts, ConsentRequestEntity.StateEnum.WITHDRAWN)
    );
  }

  private long sumStates(Map<ConsentRequestEntity.StateEnum, Long> counts, ConsentRequestEntity.StateEnum... states) {
    return Arrays.stream(states).mapToLong(state -> counts.getOrDefault(state, 0L)).sum();
  }

  private ConsentRequestProducerViewDto toConsentRequestProducerViewDto(ConsentRequestEntity entity) {
    return consentRequestMapper.toConsentRequestProducerViewDto(
        entity,
        dataRequestEnrichmentService.toEnrichedDto(entity.getDataRequest())
    );
  }

  private List<ConsentRequestConsumerViewV2Dto> merge(
      @NonNull List<ConsentRequestEntity> existingConsentRequests,
      @NonNull List<UidDto> authorizedUids
  ) {

    return authorizedUids.stream()
        .map(uidDto -> existingConsentRequests.stream()
            .filter(existingConsentRequest -> uidDto.uid().equals(existingConsentRequest.getDataProducerUid()))
            .findFirst()
            .map(existingConsentRequest -> consentRequestMapper.toConsentRequestConsumerViewV2Dto(existingConsentRequest, uidDto.name()))
            .orElse(ConsentRequestConsumerViewV2Dto.builder()
                .id(null)
                .dataProducerUid(uidDto.uid())
                .name(uidDto.name())
                .stateCode(ConsentRequestStateEnum.NOT_CREATED)
                .build()))
        .toList();
  }

}
