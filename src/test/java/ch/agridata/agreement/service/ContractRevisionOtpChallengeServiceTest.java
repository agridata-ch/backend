package ch.agridata.agreement.service;

import static ch.agridata.agreement.utils.DataRequestTestUtils.CONTRACT_REVISION_ID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import ch.agridata.agreement.dto.OtpChallengeDto;
import ch.agridata.agreement.dto.SignatureSlotCodeEnum;
import ch.agridata.agreement.persistence.ContractRevisionEntity;
import ch.agridata.agreement.persistence.OtpChallengeEntity;
import ch.agridata.common.exceptions.ContractTemplateOutdatedException;
import ch.agridata.common.security.AgridataSecurityIdentity;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.NotFoundException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ContractRevisionOtpChallengeServiceTest {
  @InjectMocks
  private ContractRevisionOtpChallengeService contractRevisionOtpChallengeService;

  @Mock
  private OtpChallengeService otpChallengeService;

  @Mock
  private AgridataSecurityIdentity agridataSecurityIdentity;

  @Mock
  private ContractRevisionQueryService contractRevisionQueryService;

  private static final UUID USER_ID = UUID.randomUUID();
  private static final String PHONE = "+41791234567";
  private static final String OUTDATED_VERSION = "0.9";

  @Test
  void givenValidInput_whenCreateOtpChallenge_thenReturnDto() {
    SignatureSlotCodeEnum slotCode = SignatureSlotCodeEnum.DATA_CONSUMER_01;
    LocalDateTime expiry = LocalDateTime.now().plusMinutes(5);

    when(agridataSecurityIdentity.getUserId()).thenReturn(USER_ID);
    when(agridataSecurityIdentity.getMobileNumberOrElseThrow()).thenReturn(PHONE);

    when(contractRevisionQueryService.getAsConsumer(CONTRACT_REVISION_ID))
        .thenReturn(currentRevision());

    OtpChallengeEntity challengeEntity = OtpChallengeEntity.builder()
        .id(UUID.randomUUID())
        .expiresAt(expiry)
        .phoneNumberSnapshot(PHONE)
        .build();

    when(otpChallengeService.createChallenge(USER_ID, CONTRACT_REVISION_ID, slotCode, PHONE))
        .thenReturn(challengeEntity);
    when(otpChallengeService.getResendCooldown()).thenReturn(Duration.ofSeconds(30));

    OtpChallengeDto result = contractRevisionOtpChallengeService.createOtpChallengeAsConsumer(CONTRACT_REVISION_ID, slotCode);

    assertThat(result).isNotNull();
    assertThat(result.challengeId()).isEqualTo(challengeEntity.getId());
    assertThat(result.expiresAt()).isEqualTo(expiry);
    assertThat(result.retryAfterSeconds()).isEqualTo(30);
    assertThat(result.maskedPhoneNumber()).isEqualTo("+41 *******67");
  }

  @Test
  void givenContractNotFound_whenCreateOtpChallenge_thenThrowValidationException() {
    when(contractRevisionQueryService.getAsConsumer(CONTRACT_REVISION_ID))
        .thenThrow(new NotFoundException(CONTRACT_REVISION_ID.toString()));

    assertThatThrownBy(
        () -> contractRevisionOtpChallengeService.createOtpChallengeAsConsumer(CONTRACT_REVISION_ID,
            SignatureSlotCodeEnum.DATA_CONSUMER_01))
        .isInstanceOf(NotFoundException.class)
        .hasMessage(CONTRACT_REVISION_ID.toString());
  }

  @ParameterizedTest
  @EnumSource(value = SignatureSlotCodeEnum.class, names = {"DATA_PROVIDER_01", "DATA_PROVIDER_02"})
  void givenInvalidSlotIdByConsumer_whenCreateOtpChallenge_thenThrowValidationException(SignatureSlotCodeEnum signatureSlotCode) {
    when(contractRevisionQueryService.getAsConsumer(CONTRACT_REVISION_ID))
        .thenReturn(currentRevision());

    assertThatThrownBy(() -> contractRevisionOtpChallengeService.createOtpChallengeAsConsumer(CONTRACT_REVISION_ID, signatureSlotCode))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("Invalid consumer signature slot id");
  }

  @ParameterizedTest
  @EnumSource(value = SignatureSlotCodeEnum.class, names = {"DATA_CONSUMER_01", "DATA_CONSUMER_02"})
  void givenInvalidSlotIdByProvider_whenCreateOtpChallenge_thenThrowValidationException(SignatureSlotCodeEnum signatureSlotCode) {
    when(contractRevisionQueryService.getAsProvider(CONTRACT_REVISION_ID))
        .thenReturn(currentRevision());

    assertThatThrownBy(() -> contractRevisionOtpChallengeService.createOtpChallengeAsProvider(CONTRACT_REVISION_ID,
        signatureSlotCode))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining("Invalid provider signature slot id");
  }

  @Test
  void givenContractNotAssignedToCurrentProvider_whenCreateOptChallenge_thenThrowValidationException() {
    when(contractRevisionQueryService.getAsProvider(CONTRACT_REVISION_ID))
        .thenThrow(new NotFoundException(CONTRACT_REVISION_ID.toString()));

    assertThatThrownBy(() -> contractRevisionOtpChallengeService.createOtpChallengeAsProvider(CONTRACT_REVISION_ID,
        SignatureSlotCodeEnum.DATA_PROVIDER_01))
        .isInstanceOf(NotFoundException.class)
        .hasMessageContaining(CONTRACT_REVISION_ID.toString());
  }

  @Test
  void givenOutdatedContractTemplate_whenCreateOtpChallengeAsConsumer_thenThrowContractTemplateOutdatedException() {
    when(contractRevisionQueryService.getAsConsumer(CONTRACT_REVISION_ID))
        .thenReturn(ContractRevisionEntity.builder().contractTemplateVersion(OUTDATED_VERSION).build());

    assertThatThrownBy(() -> contractRevisionOtpChallengeService.createOtpChallengeAsConsumer(CONTRACT_REVISION_ID,
        SignatureSlotCodeEnum.DATA_CONSUMER_01))
        .isInstanceOf(ContractTemplateOutdatedException.class);
    verifyNoInteractions(otpChallengeService);
  }

  @Test
  void givenOutdatedContractTemplate_whenCreateOtpChallengeAsProvider_thenThrowContractTemplateOutdatedException() {
    when(contractRevisionQueryService.getAsProvider(CONTRACT_REVISION_ID))
        .thenReturn(ContractRevisionEntity.builder().contractTemplateVersion(OUTDATED_VERSION).build());

    assertThatThrownBy(() -> contractRevisionOtpChallengeService.createOtpChallengeAsProvider(CONTRACT_REVISION_ID,
        SignatureSlotCodeEnum.DATA_PROVIDER_01))
        .isInstanceOf(ContractTemplateOutdatedException.class);
    verifyNoInteractions(otpChallengeService);
  }

  @Test
  void givenShortPhoneNumber_whenCreateOtpChallenge_thenMaskCorrectly() {
    String shortPhone = "123";
    when(agridataSecurityIdentity.getUserId()).thenReturn(USER_ID);
    when(agridataSecurityIdentity.getMobileNumberOrElseThrow()).thenReturn(shortPhone);
    when(contractRevisionQueryService.getAsConsumer(any()))
        .thenReturn(currentRevision());

    OtpChallengeEntity challengeEntity = OtpChallengeEntity.builder()
        .phoneNumberSnapshot(shortPhone)
        .build();

    when(otpChallengeService.createChallenge(any(), any(), any(), any())).thenReturn(challengeEntity);
    when(otpChallengeService.getResendCooldown()).thenReturn(Duration.ZERO);

    OtpChallengeDto result =
        contractRevisionOtpChallengeService.createOtpChallengeAsConsumer(CONTRACT_REVISION_ID, SignatureSlotCodeEnum.DATA_CONSUMER_01);

    assertThat(result.maskedPhoneNumber()).isEqualTo("****");
  }

  private static ContractRevisionEntity currentRevision() {
    return ContractRevisionEntity.builder()
        .contractTemplateVersion(ContractTemplateVersionEnum.current().getVersion())
        .build();
  }
}
