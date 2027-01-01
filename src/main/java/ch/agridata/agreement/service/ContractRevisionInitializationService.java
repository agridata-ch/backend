package ch.agridata.agreement.service;

import ch.agridata.agreement.mapper.ContractRevisionMapper;
import ch.agridata.agreement.persistence.ContractRevisionEntity;
import ch.agridata.agreement.persistence.ContractRevisionRepository;
import ch.agridata.agreement.persistence.DataRequestDataProductEntity;
import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.burregister.api.BurRegisterServiceApi;
import ch.agridata.common.exceptions.TechnicalException;
import ch.agridata.product.api.DataProductApi;
import ch.agridata.product.dto.DataProductDto;
import ch.agridata.product.dto.DataSourceSystemDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

/**
 * Initializes a new contract revision for a data request. After initialization, the contract revision is assigned to the request.
 *
 * @CommentLastReviewed 2026-03-16
 */

@ApplicationScoped
@RequiredArgsConstructor
public class ContractRevisionInitializationService {

  private final ContractRevisionRepository contractRevisionRepository;
  private final ContractRevisionMapper contractRevisionMapper;
  private final DataProductApi dataproductApi;
  private final BurRegisterServiceApi burRegisterServiceApi;
  private final ContractRevisionPdfService contractRevisionPdfService;

  @Transactional
  public ContractRevisionEntity createAndAssignInitialRevision(DataRequestEntity dataRequest) {
    if (dataRequest.getCurrentContractRevisionId() != null) {
      throw new TechnicalException("Data request already has a contract revision");
    }

    List<UUID> productIds = dataRequest.getDataProducts()
        .stream()
        .map(DataRequestDataProductEntity::getDataProductId)
        .toList();

    DataSourceSystemDto dataSourceSystem = dataproductApi.getDataSourceSystem(dataRequest.getDataSourceSystemId());
    List<DataProductDto> dataProductDtos = dataproductApi.getActiveProductsByIds(productIds);

    var dataProvider = burRegisterServiceApi.getByUid(dataSourceSystem.dataProvider().uid());

    ContractRevisionEntity revision =
        contractRevisionMapper.toInitialEntity(
            dataRequest,
            dataProvider,
            dataSourceSystem,
            dataProductDtos
        );
    revision.setContractTemplateVersion(ContractTemplateVersionEnum.current().getVersion());
    contractRevisionPdfService.generateAndUploadPdf(revision);
    contractRevisionRepository.persist(revision);
    dataRequest.setCurrentContractRevisionId(revision.getId());

    return revision;
  }
}
