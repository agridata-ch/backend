package ch.agridata.agreement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.agreement.persistence.DataRequestEntity.DataRequestStateEnum;
import ch.agridata.agreement.persistence.DataRequestRepository;
import ch.agridata.common.exceptions.InvalidStateException;
import ch.agridata.common.security.AgridataSecurityIdentity;
import jakarta.ws.rs.NotFoundException;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for {@link DataRequestLogoWriter}.
 *
 * @CommentLastReviewed 2026-12-16
 */
@ExtendWith(MockitoExtension.class)
class DataRequestLogoWriterTest {

  private static final UUID REQUEST_ID = UUID.randomUUID();
  private static final String CONSUMER_UID = "CHE123456789";
  private static final byte[] PNG_BYTES = {1, 2, 3};

  @Mock
  AgridataSecurityIdentity agridataSecurityIdentity;

  @Mock
  DataRequestRepository dataRequestRepository;

  @InjectMocks
  DataRequestLogoWriter writer;

  @Test
  void givenDraftDataRequest_whenStore_thenLogoIsSet() {
    var entity = givenOwnedDataRequestInState(DataRequestStateEnum.DRAFT);

    writer.store(REQUEST_ID, PNG_BYTES);

    assertThat(entity.getDataConsumerLogo()).isEqualTo(PNG_BYTES);
    assertThat(entity.getDataConsumerLogoType()).isEqualTo("image/png");
  }

  // store() must re-check the state itself, independent of the earlier pre-check, as the state can change meanwhile
  @ParameterizedTest
  @EnumSource(value = DataRequestStateEnum.class, names = "DRAFT", mode = EnumSource.Mode.EXCLUDE)
  void givenNonDraftDataRequest_whenStore_thenRejectedAndLogoUnchanged(DataRequestStateEnum state) {
    var entity = givenOwnedDataRequestInState(state);

    assertThatThrownBy(() -> writer.store(REQUEST_ID, PNG_BYTES))
        .isInstanceOf(InvalidStateException.class)
        .hasMessageEndingWith("is not in status draft");
    assertThat(entity.getDataConsumerLogo()).isNull();
    assertThat(entity.getDataConsumerLogoType()).isNull();
  }

  @ParameterizedTest
  @EnumSource(value = DataRequestStateEnum.class, names = "DRAFT", mode = EnumSource.Mode.EXCLUDE)
  void givenNonDraftDataRequest_whenAssertDraftOwnedByCurrentConsumer_thenRejected(DataRequestStateEnum state) {
    givenOwnedDataRequestInState(state);

    assertThatThrownBy(() -> writer.assertDraftOwnedByCurrentConsumer(REQUEST_ID))
        .isInstanceOf(InvalidStateException.class)
        .hasMessageEndingWith("is not in status draft");
  }

  @Test
  void givenDataRequestNotOwned_whenStore_thenNotFound() {
    when(agridataSecurityIdentity.getUidOrElseThrow()).thenReturn(CONSUMER_UID);
    when(dataRequestRepository.findByIdAndDataConsumerUid(REQUEST_ID, CONSUMER_UID)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> writer.store(REQUEST_ID, PNG_BYTES))
        .isInstanceOf(NotFoundException.class);
  }

  private DataRequestEntity givenOwnedDataRequestInState(DataRequestStateEnum state) {
    var entity = DataRequestEntity.builder().stateCode(state).build();
    when(agridataSecurityIdentity.getUidOrElseThrow()).thenReturn(CONSUMER_UID);
    when(dataRequestRepository.findByIdAndDataConsumerUid(REQUEST_ID, CONSUMER_UID)).thenReturn(Optional.of(entity));
    return entity;
  }
}
