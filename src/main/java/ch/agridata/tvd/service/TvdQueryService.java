package ch.agridata.tvd.service;

import ch.agridata.tvd.api.TvdApi;
import ch.agridata.tvd.dto.TvdEquidOwnerUidDto;
import ch.agridata.tvd.dto.TvdLegalUnitDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RestClient;

/**
 * Provides the application-scoped implementation of {@link TvdApi}. Delegates TVD Animal Tracing API
 * calls to the configured REST client and exposes a simplified method that returns only the
 * response payload data for an AGATE login ID.
 *
 * @CommentLastReviewed 2025-12-29
 */
@ApplicationScoped
@Slf4j
public class TvdQueryService implements TvdApi {

  @ConfigProperty(name = "agridata.tvd-equid-owner-dropdown.enabled", defaultValue = "false")
  boolean featureEnabled;

  private final TvdAnimalTracingApiRestClient tvdAnimalTracingApiRestClient;

  @Inject
  public TvdQueryService(@RestClient TvdAnimalTracingApiRestClient tvdAnimalTracingApiRestClient) {
    this.tvdAnimalTracingApiRestClient = tvdAnimalTracingApiRestClient;
  }

  @Override
  public List<TvdEquidOwnerUidDto.Data> fetchEquidOwnerLegalUnits(@NonNull String agateLoginId) {
    return tvdAnimalTracingApiRestClient.fetchEquidOwnerLegalUnits(agateLoginId).data();
  }

  @Override
  @Retry(maxRetries = 1, abortOn = TvdNotFoundException.class)
  @Timeout(value = 2, unit = ChronoUnit.SECONDS)
  @Fallback(fallbackMethod = "fallbackLegalUnit")
  public Optional<TvdLegalUnitDto> fetchLegalUnit(@NonNull String uid) {
    // TODO: Check for the new feature flag, the logic of this check will change soon.
    if (!featureEnabled) {
      return Optional.empty();
    }
    return Optional.of(tvdAnimalTracingApiRestClient.fetchLegalUnit(uid));
  }

  @SuppressWarnings("unused")
  private Optional<TvdLegalUnitDto> fallbackLegalUnit(@NonNull String uid, Throwable throwable) {
    log.warn("Could not load the legal unit for uid={} from TVD, continuing without it", uid);
    return Optional.empty();
  }
}
