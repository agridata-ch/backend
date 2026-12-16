package ch.agridata.datatransferv2.service.flows;

import ch.agridata.datatransferv2.service.AgridataFlow;
import ch.agridata.datatransferv2.service.FlowContextFactory;
import ch.agridata.datatransferv2.service.FlowEnum;
import ch.agridata.datatransferv2.service.Flowable;
import ch.agridata.datatransferv2.service.task.BuildProviderRequestTask;
import ch.agridata.datatransferv2.service.task.EnsureValidConsentForProducerUidsTask;
import ch.agridata.datatransferv2.service.task.EnsureValidConsumerRequestTask;
import ch.agridata.datatransferv2.service.task.EnsureValidDataRequestTask;
import ch.agridata.datatransferv2.service.task.FilterRequestParametersTask;
import ch.agridata.datatransferv2.service.task.ResolveConsumerUidFromTokenTask;
import ch.agridata.datatransferv2.service.task.ResolveRequestedProducerUidTask;
import ch.agridata.product.dto.DataProductProviderConfigurationDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

/**
 * Flow for UID-based data transfers where the consumer is fully identified before calling the data provider.
 *
 * <p>All validation is performed upfront (pre-request). The consumer UID is extracted from the Agate token and must be
 * present, otherwise the request is rejected. The producer UID is resolved from the query parameters. Before the request
 * is forwarded to the data provider, the flow verifies that an active data request exists for the given product and that
 * the producer has granted consent to the consumer.</p>
 *
 * @CommentLastReviewed 2026-02-17
 */
@ApplicationScoped
@RequiredArgsConstructor
public class UidBasedPreValidationFlow implements Flowable {

  private final AgridataFlow agridataFlow;
  private final FlowContextFactory flowContextFactory;
  private final ResolveConsumerUidFromTokenTask resolveConsumerUidFromTokenTask;
  private final EnsureValidConsumerRequestTask ensureValidConsumerRequestTask;
  private final FilterRequestParametersTask filterRequestParametersTask;
  private final ResolveRequestedProducerUidTask resolveRequestedProducerUidTask;
  private final EnsureValidDataRequestTask ensureValidDataRequestTask;
  private final EnsureValidConsentForProducerUidsTask ensureValidConsentForProducerUidsTask;
  private final BuildProviderRequestTask buildProviderRequestTask;

  @Override
  public Response run(DataProductProviderConfigurationDto productProviderConfiguration,
                      Map<String, String> requestParameters) {
    return agridataFlow.run(
        flowContextFactory.create(FlowEnum.UID_BASED_PRE_VALIDATION, productProviderConfiguration, requestParameters),
        List.of(
            resolveConsumerUidFromTokenTask,
            ensureValidConsumerRequestTask,
            filterRequestParametersTask,
            resolveRequestedProducerUidTask,
            ensureValidDataRequestTask,
            ensureValidConsentForProducerUidsTask,
            buildProviderRequestTask),
        List.of());
  }

}
