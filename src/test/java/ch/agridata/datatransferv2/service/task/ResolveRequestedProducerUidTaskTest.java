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

class ResolveRequestedProducerUidTaskTest {

  private static final String PRODUCER_UID = "CHE987654321";

  private ResolveRequestedProducerUidTask task;

  @BeforeEach
  void setUp() {
    task = new ResolveRequestedProducerUidTask();
  }

  @Test
  void givenUidInRequestParameters_whenApply_thenProducerUidIsSet() {
    var context = createContextWithUid(PRODUCER_UID);

    var result = task.apply(context);

    assertThat(result.getProducerUids()).containsExactly(PRODUCER_UID);
  }

  @Test
  void givenDifferentUid_whenApply_thenCorrectUidIsExtracted() {
    var differentUid = "CHE111222333";
    var context = createContextWithUid(differentUid);

    var result = task.apply(context);

    assertThat(result.getProducerUids()).containsExactly(differentUid);
  }

  @ParameterizedTest
  @ValueSource(strings = {"=1+1", "CHE123;456", "CHE12345678", "CHE1234567890", "CHE123456789\n", "che123456789"})
  void givenInvalidUid_whenApply_thenRejected(String invalidUid) {
    var context = createContextWithUid(invalidUid);

    assertThatThrownBy(() -> task.apply(context)).isInstanceOf(IllegalArgumentException.class);
    assertThat(context.getProducerUids()).isNullOrEmpty();
  }

  private AgridataContext createContextWithUid(String uid) {
    return AgridataContext.builder()
        .productId(UUID.randomUUID())
        .flowEnum(FlowEnum.UID_BASED_PRE_VALIDATION)
        .requestParameters(Map.of("uid", uid))
        .build();
  }
}
