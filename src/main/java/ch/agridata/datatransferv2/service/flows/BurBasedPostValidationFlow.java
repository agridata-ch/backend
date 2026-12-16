package ch.agridata.datatransferv2.service.flows;

import ch.agridata.common.security.AgridataSecurityIdentity;
import ch.agridata.datatransferv2.service.AgridataFlow;
import ch.agridata.datatransferv2.service.FlowContextFactory;
import ch.agridata.datatransferv2.service.FlowEnum;
import ch.agridata.datatransferv2.service.Flowable;
import ch.agridata.datatransferv2.service.task.BuildProviderRequestTask;
import ch.agridata.datatransferv2.service.task.EnsureValidConsentForProducerBursTask;
import ch.agridata.datatransferv2.service.task.EnsureValidConsumerRequestTask;
import ch.agridata.datatransferv2.service.task.EnsureValidDataRequestTask;
import ch.agridata.datatransferv2.service.task.FilterRequestParametersTask;
import ch.agridata.datatransferv2.service.task.ResolveConsumerUidFromResponseHeaderTask;
import ch.agridata.datatransferv2.service.task.ResolveConsumerUidFromTokenTask;
import ch.agridata.datatransferv2.service.task.ResolveRequestedDateTask;
import ch.agridata.datatransferv2.service.task.ResolveRequestedProducerBurTask;
import ch.agridata.product.dto.DataProductProviderConfigurationDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

/**
 * Flow for BUR-based data transfers where the consumer UID is not necessarily known before calling the data provider.
 *
 * <p>The consumer UID is attempted to be resolved from the Agate token but is not required. The producer BUR is resolved
 * from the query parameters. If the consumer UID was already present in the token, data request and consent validation
 * are performed immediately before forwarding the request to the data provider. Otherwise, the request is forwarded
 * first, and the consumer UID is resolved from the provider's {@code AGRIDATA-CONSUMER-UID} response header, after
 * which data request and consent validation are performed.</p>
 *
 * @CommentLastReviewed 2026-02-26
 */
@ApplicationScoped
@RequiredArgsConstructor
public class BurBasedPostValidationFlow implements Flowable {

  private final AgridataFlow agridataFlow;
  private final FlowContextFactory flowContextFactory;
  private final AgridataSecurityIdentity agridataSecurityIdentity;
  private final ResolveConsumerUidFromTokenTask resolveConsumerUidFromTokenTask;
  private final EnsureValidConsumerRequestTask ensureValidConsumerRequestTask;
  private final FilterRequestParametersTask filterRequestParametersTask;
  private final ResolveRequestedProducerBurTask resolveRequestedProducerBurTask;
  private final ResolveRequestedDateTask resolveRequestedDateTask;
  private final EnsureValidDataRequestTask ensureValidDataRequestTask;
  private final ResolveConsumerUidFromResponseHeaderTask resolveConsumerUidFromResponseHeaderTask;
  private final EnsureValidConsentForProducerBursTask ensureValidConsentForProducerBursTask;
  private final BuildProviderRequestTask buildProviderRequestTask;

  @Override
  public Response run(DataProductProviderConfigurationDto productProviderConfiguration,
                      Map<String, String> requestParameters) {

    var initContext = flowContextFactory.create(FlowEnum.BUR_BASED_POST_VALIDATION, productProviderConfiguration, requestParameters);

    if (agridataSecurityIdentity.getUid().isPresent()) {
      return agridataFlow.run(initContext,
          List.of(
              ensureValidConsumerRequestTask,
              filterRequestParametersTask,
              resolveRequestedProducerBurTask,
              resolveRequestedDateTask,
              resolveConsumerUidFromTokenTask,
              ensureValidDataRequestTask,
              ensureValidConsentForProducerBursTask,
              buildProviderRequestTask),
          List.of());
    }

    return agridataFlow.run(initContext,
        List.of(
            ensureValidConsumerRequestTask,
            filterRequestParametersTask,
            resolveRequestedProducerBurTask,
            resolveRequestedDateTask,
            buildProviderRequestTask),
        List.of(
            resolveConsumerUidFromResponseHeaderTask,
            ensureValidDataRequestTask,
            ensureValidConsentForProducerBursTask
        ));
  }
}
