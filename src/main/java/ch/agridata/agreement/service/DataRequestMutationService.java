package ch.agridata.agreement.service;

import static ch.agridata.common.utils.AuthenticationUtil.ADMIN_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.CONSUMER_ROLE;

import ch.agridata.agreement.dto.DataRequestDto;
import ch.agridata.agreement.dto.DataRequestUpdateDto;
import ch.agridata.agreement.dto.DataRequestValidRedirectUriRegexUpdateDto;
import ch.agridata.agreement.mapper.DataRequestMapper;
import ch.agridata.agreement.persistence.DataRequestDataProductEntity;
import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.agreement.persistence.DataRequestRepository;
import ch.agridata.burregister.api.BurRegisterServiceApi;
import ch.agridata.common.exceptions.DraftLimitExceededException;
import ch.agridata.common.exceptions.InvalidStateException;
import ch.agridata.common.security.AgridataSecurityIdentity;
import ch.agridata.product.api.DataProductApi;
import ch.agridata.product.dto.DataProductDto;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.NotFoundException;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;

/**
 * Implements mutations on data requests. It ensures consistent state changes and enforces validation.
 *
 * @CommentLastReviewed 2025-08-25
 */

@ApplicationScoped
@RequiredArgsConstructor
public class DataRequestMutationService {

  private static final int MAX_DRAFTS_PER_CONSUMER = 10;

  private final DataRequestRepository dataRequestRepository;
  private final DataRequestMapper dataRequestMapper;
  private final AgridataSecurityIdentity agridataSecurityIdentity;
  private final BurRegisterServiceApi burRegisterServiceApi;
  private final HumanFriendlyIdService humanFriendlyIdService;
  private final DataProductApi dataProductApi;
  private final DataRequestEnrichmentService dataRequestEnrichmentService;

  @Transactional
  @RolesAllowed(CONSUMER_ROLE)
  public DataRequestDto createDataRequestDraft(DataRequestUpdateDto dataRequestDto) {
    var countDrafts = dataRequestRepository.countByDataConsumerUidAndState(
        agridataSecurityIdentity.getUidOrElseThrow(),
        DataRequestEntity.DataRequestStateEnum.DRAFT
    );
    if (countDrafts >= MAX_DRAFTS_PER_CONSUMER) {
      throw new DraftLimitExceededException(MAX_DRAFTS_PER_CONSUMER);
    }

    var burCompany = burRegisterServiceApi.getByUidOfCurrentUser();
    var dataRequestEntity = DataRequestEntity.builder()
        .humanFriendlyId(humanFriendlyIdService.getHumanFriendlyIdForDataRequest())
        .dataConsumerUid(agridataSecurityIdentity.getUidOrElseThrow())
        .dataConsumerLegalName(burCompany.legalName())
        .stateCode(DataRequestEntity.DataRequestStateEnum.DRAFT)
        .consumerSignatureType(ch.agridata.agreement.persistence.SignatureTypeEnum.COLLECTIVE_SIGNATURE)
        .providerSignatureType(ch.agridata.agreement.persistence.SignatureTypeEnum.COLLECTIVE_SIGNATURE)
        .build();
    return updateEntityWithDto(dataRequestDto, dataRequestEntity);
  }

  @Transactional
  @RolesAllowed(CONSUMER_ROLE)
  public DataRequestDto updateDataRequestDetails(UUID requestId, DataRequestUpdateDto dataRequestDto) {
    var entity = dataRequestRepository.findByIdAndDataConsumerUid(requestId, agridataSecurityIdentity.getUidOrElseThrow())
        .orElseThrow(() -> new NotFoundException(requestId.toString()));
    if (!DataRequestEntity.DataRequestStateEnum.DRAFT.equals(entity.getStateCode())) {
      throw new InvalidStateException("Data request with id " + entity.getId() + " is not in status draft");
    }
    return updateEntityWithDto(dataRequestDto, entity);
  }

  @Transactional
  @RolesAllowed(CONSUMER_ROLE)
  public void deleteDataRequest(UUID requestId) {
    String uid = agridataSecurityIdentity.getUidOrElseThrow();

    long deleted = dataRequestRepository.archiveDraftByIdAndConsumerUid(requestId, uid);
    if (deleted == 1) {
      return;
    }

    boolean exists = dataRequestRepository.existsByIdAndConsumerUid(requestId, uid);
    if (!exists) {
      throw new NotFoundException(requestId.toString());
    }

    throw new InvalidStateException("Data request is not in state DRAFT");
  }

  @Transactional
  @RolesAllowed(ADMIN_ROLE)
  public DataRequestDto updateValidRedirectUriRegex(UUID requestId, DataRequestValidRedirectUriRegexUpdateDto dto) {
    var entity = dataRequestRepository.findByIdOptional(requestId)
        .orElseThrow(() -> new NotFoundException(requestId.toString()));

    if (dto.validRedirectUriRegex() == null || dto.validRedirectUriRegex().isEmpty()) {
      entity.setValidRedirectUriRegex(null);
    } else {
      throwIfInvalid(dto.validRedirectUriRegex());
      entity.setValidRedirectUriRegex(dto.validRedirectUriRegex());
    }
    return dataRequestEnrichmentService.toEnrichedDto(entity);
  }

  private void throwIfInvalid(String redirectUriRegex) {
    try {
      Pattern.compile(redirectUriRegex);
    } catch (PatternSyntaxException _) {
      throw new ValidationException("Invalid redirect URI regex");
    }
  }

  private DataRequestDto updateEntityWithDto(
      DataRequestUpdateDto dataRequestDto,
      DataRequestEntity entity
  ) {
    Set<UUID> existingProductIds = entity.getDataProducts().stream()
        .map(DataRequestDataProductEntity::getDataProductId)
        .collect(Collectors.toSet());
    List<DataProductDto> products = loadProducts(dataRequestDto.products());
    validateProducts(products, existingProductIds);
    var dataSourceSystemId = resolveDataSourceSystemId(products);

    dataRequestMapper.updateEntity(dataRequestDto, dataSourceSystemId, entity);
    dataRequestRepository.persist(entity);
    return dataRequestEnrichmentService.toEnrichedDto(entity);
  }

  private void validateProducts(List<DataProductDto> products, Set<UUID> existingProductIds) {
    products.forEach(product -> validateNotDeprecated(product, existingProductIds));

    if (products.stream().map(DataProductDto::dataSourceSystemCode).distinct().count() > 1) {
      throw new ValidationException("Cannot process request: all products must share the same data source system");
    }

    if (products.stream().map(DataProductDto::consentRequired).distinct().count() > 1) {
      throw new ValidationException("Cannot process request: all products must have the same consent requirement");
    }
  }

  private UUID resolveDataSourceSystemId(List<DataProductDto> products) {
    if (products.isEmpty()) {
      return null;
    }
    return dataProductApi.getDataSourceSystemIdOfActiveProduct(products.getFirst().id());
  }

  private void validateNotDeprecated(DataProductDto product, Set<UUID> existingProductIds) {
    boolean isNewProduct = !existingProductIds.contains(product.id());
    if (product.deprecatedSince() != null && isNewProduct) {
      throw new ValidationException("Cannot process request: data product " + product.id() + " is deprecated");
    }
  }

  private List<DataProductDto> loadProducts(List<UUID> productIds) {
    if (productIds == null || productIds.isEmpty()) {
      return List.of();
    }
    return productIds.stream()
        .map(this::getProductOrThrowValidation)
        .toList();
  }

  private DataProductDto getProductOrThrowValidation(UUID id) {
    try {
      return dataProductApi.getActiveProductById(id);
    } catch (NotFoundException e) {
      throw new ValidationException("Cannot process request: data product " + id + " not found", e);
    }
  }
}
