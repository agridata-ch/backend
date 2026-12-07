package ch.agridata.agreement.mapper;

import ch.agridata.agreement.dto.ConsentRequestChangeEnum;
import ch.agridata.agreement.dto.ConsentRequestConsumerViewV2Dto;
import ch.agridata.agreement.dto.ConsentRequestFundamentalViewDto;
import ch.agridata.agreement.dto.ConsentRequestOpenedDto;
import ch.agridata.agreement.dto.ConsentRequestProducerViewDto;
import ch.agridata.agreement.dto.ConsentRequestProducerViewV2Dto;
import ch.agridata.agreement.dto.ConsentRequestStateEnum;
import ch.agridata.agreement.dto.DataRequestConsumerDisplayNameDto;
import ch.agridata.agreement.dto.DataRequestDto;
import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.ConsentRequestFundamentalViewEntity;
import ch.agridata.common.dto.PageResponseDto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ValueMapping;

/**
 * Transforms consent request data between transport and storage formats. It supports seamless communication between application layers.
 *
 * @CommentLastReviewed 2026-07-29
 */

@Mapper(componentModel = "jakarta")
public interface ConsentRequestMapper {

  static LocalDate toLocalDate(LocalDateTime dateTime) {
    return dateTime != null ? dateTime.toLocalDate() : null;
  }

  @Mapping(target = "id", source = "entity.id")
  @Mapping(target = "dataRequest", source = "dataRequest")
  @Mapping(target = "stateCode", source = "entity.stateCode")
  @Mapping(target = "showStateAsMigrated", source = "entity.showStateAsMigrated")
  @Mapping(target = "dataProducerBur", source = "entity.dataProducerBur")
  ConsentRequestProducerViewDto toConsentRequestProducerViewDto(ConsentRequestEntity entity, DataRequestDto dataRequest);

  /**
   * Reduces the multilingual data consumer display name to its German string for the legacy (v1) producer view.
   */
  default String toV1DisplayName(DataRequestConsumerDisplayNameDto displayName) {
    return displayName == null ? null : displayName.de();
  }

  ConsentRequestProducerViewV2Dto toConsentRequestProducerViewV2Dto(ConsentRequestEntity entity);

  @Mapping(target = "name", source = "uidName")
  ConsentRequestConsumerViewV2Dto toConsentRequestConsumerViewV2Dto(ConsentRequestEntity entity, String uidName);

  @ValueMapping(source = "NOT_CREATED", target = MappingConstants.NULL)
  ConsentRequestEntity.StateEnum toEntityStateEnum(ConsentRequestStateEnum stateEnum);

  ConsentRequestOpenedDto toConsentRequestOpenedDto(ConsentRequestEntity entity, ConsentRequestChangeEnum change);

  @Mapping(target = "lastModifiedDateTime", source = "modifiedAt")
  ConsentRequestFundamentalViewDto toConsentRequestFundamentalViewDto(ConsentRequestFundamentalViewEntity entity);

  PageResponseDto<ConsentRequestFundamentalViewDto> toPagedConsentRequestFundamentalViewDto(
      PageResponseDto<ConsentRequestFundamentalViewEntity> pagedEntities);
}
