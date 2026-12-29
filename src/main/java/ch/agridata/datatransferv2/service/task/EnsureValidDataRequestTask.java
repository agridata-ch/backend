package ch.agridata.datatransferv2.service.task;

import static ch.agridata.datatransferv2.service.AgridataContext.DATA_REQUEST_ID_PARAMETER;

import ch.agridata.agreement.api.DataRequestApi;
import ch.agridata.common.exceptions.ConsentNotGrantedException;
import ch.agridata.datatransferv2.service.AgridataContext;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ValidationException;
import java.util.Optional;
import java.util.UUID;
import java.util.function.UnaryOperator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Verifies that the consumer has an active data request that includes the requested product.
 * A data request must be active and contain the productId in its product list.
 * If the consumer supplied a dataRequestId parameter, it must be one of those data requests
 * (trust boundary: a consumer must not attach consent requests to foreign data requests);
 * the narrowing to that id happens in {@link AgridataContext#getValidDataRequestIds()}.
 *
 * @CommentLastReviewed 2026-08-31
 */
@ApplicationScoped
@RequiredArgsConstructor
@Slf4j
public class EnsureValidDataRequestTask implements UnaryOperator<AgridataContext> {

  private final DataRequestApi dataRequestApi;

  @Override
  public AgridataContext apply(final AgridataContext context) {
    var productId = context.getProductId();
    var consumerUid = context.getConsumerUid();

    log.debug("Checking data requests for consumerUid={}, productId={}", consumerUid, productId);

    var activeDataRequestIds = dataRequestApi.getActiveDataRequestIdsForConsumerAndProduct(consumerUid, productId);

    if (activeDataRequestIds.isEmpty()) {
      log.warn("No active data request found for consumerUid={}, productId={}", consumerUid, productId);
      throw new ConsentNotGrantedException("No active data request found for the requested product");
    }

    var requestedDataRequestId = Optional.ofNullable(context.getRequestParameters().get(DATA_REQUEST_ID_PARAMETER))
        .map(EnsureValidDataRequestTask::parseDataRequestId);
    var validDataRequestIds = requestedDataRequestId
        .map(requested -> activeDataRequestIds.stream().filter(requested::equals).toList())
        .orElse(activeDataRequestIds);

    if (validDataRequestIds.isEmpty()) {
      log.warn("No valid data request found for consumerUid={}, productId={}, requestedDataRequestId={}",
          consumerUid,
          productId,
          requestedDataRequestId);
      throw new ConsentNotGrantedException("No valid data request found for the requested product");
    }

    context.setValidDataRequestIds(validDataRequestIds);

    log.debug("Found {} valid data request(s) for productId={}", validDataRequestIds.size(), productId);

    return context;
  }

  private static UUID parseDataRequestId(String value) {
    try {
      return UUID.fromString(value);
    } catch (IllegalArgumentException e) {
      throw new ValidationException("Invalid value for parameter '" + DATA_REQUEST_ID_PARAMETER + "': " + value, e);
    }
  }
}
