package ch.agridata.product.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link DataProductDto}. Verifies when a list of products counts as BUR-based.
 *
 * @CommentLastReviewed 2026-12-08
 */
class DataProductDtoTest {

  @Test
  void givenProductWithoutFlowCode_whenIsAnyBurBased_thenItCountsAsNotBurBased() {
    var products = List.of(
        DataProductDto.builder().build(),
        DataProductDto.builder().flowCode(FlowCodeEnum.UID_BASED_PRE_VALIDATION).build()
    );

    assertThat(DataProductDto.isAnyBurBased(products)).isFalse();
  }

  @Test
  void givenOneBurBasedProduct_whenIsAnyBurBased_thenTrue() {
    var products = List.of(
        DataProductDto.builder().build(),
        DataProductDto.builder().flowCode(FlowCodeEnum.BUR_BASED_PRE_VALIDATION).build()
    );

    assertThat(DataProductDto.isAnyBurBased(products)).isTrue();
  }
}
