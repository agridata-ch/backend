package ch.agridata.tvd.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import ch.agridata.tvd.dto.TvdEquidOwnerUidDto;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TvdQueryServiceTest {

  @Mock
  TvdAnimalTracingApiRestClient restClient;

  @InjectMocks
  TvdQueryService tvdQueryService;

  @Test
  void givenEndpointDisabled_whenFetchEquidOwnerLegalUnits_thenReturnEmptyListWithoutCall() {
    tvdQueryService.equidOwnerEndpointEnabled = false;

    var result = tvdQueryService.fetchEquidOwnerLegalUnits("3477589");

    assertThat(result).isEmpty();
    verifyNoInteractions(restClient);
  }

  @Test
  void givenEndpointEnabled_whenFetchEquidOwnerLegalUnits_thenReturnData() {
    tvdQueryService.equidOwnerEndpointEnabled = true;
    var data = TvdEquidOwnerUidDto.Data.builder().uid("CHE123456789").build();
    when(restClient.fetchEquidOwnerLegalUnits("3477589")).thenReturn(new TvdEquidOwnerUidDto(List.of(data)));

    var result = tvdQueryService.fetchEquidOwnerLegalUnits("3477589");

    assertThat(result).containsExactly(data);
  }
}
