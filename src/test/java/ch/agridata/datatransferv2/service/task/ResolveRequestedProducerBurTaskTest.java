package ch.agridata.datatransferv2.service.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import ch.agridata.datatransferv2.service.AgridataContext;
import ch.agridata.datatransferv2.service.FlowEnum;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ResolveRequestedProducerBurTaskTest {

  private static final String PRODUCER_BUR = "A12345678";

  private ResolveRequestedProducerBurTask task;

  @BeforeEach
  void setUp() {
    task = new ResolveRequestedProducerBurTask();
  }

  @Test
  void givenBurInRequestParameters_whenApply_thenProducerBurIsSet() {
    var context = createContextWithBur(PRODUCER_BUR);

    var result = task.apply(context);

    assertThat(result.getProducerBurs()).containsExactly(PRODUCER_BUR);
  }

  @Test
  void givenDifferentBur_whenApply_thenCorrectBurIsExtracted() {
    var differentBur = "B98765432";
    var context = createContextWithBur(differentBur);

    var result = task.apply(context);

    assertThat(result.getProducerBurs()).containsExactly(differentBur);
  }

  @ParameterizedTest
  @ValueSource(strings = {"=1+1+1+1", "A1234;567", "A123456", "A123456789", "A1234567\n"})
  void givenInvalidBur_whenApply_thenRejected(String invalidBur) {
    var context = createContextWithBur(invalidBur);

    assertThatThrownBy(() -> task.apply(context)).isInstanceOf(IllegalArgumentException.class);
    assertThat(context.getProducerBurs()).isNullOrEmpty();
  }

  private AgridataContext createContextWithBur(String bur) {
    return AgridataContext.builder()
        .productId(UUID.randomUUID())
        .flowEnum(FlowEnum.BUR_BASED_POST_VALIDATION)
        .requestParameters(Map.of("bur", bur))
        .build();
  }
}
