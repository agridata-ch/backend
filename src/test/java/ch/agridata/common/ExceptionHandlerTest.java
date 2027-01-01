package ch.agridata.common;

import static ch.agridata.common.filters.PreSecurityMdcFilter.REQUEST_ID_MDC_FIELD;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ch.agridata.common.dto.DataProviderExceptionDto;
import ch.agridata.common.dto.ExceptionDto;
import ch.agridata.common.dto.ExceptionEnum;
import ch.agridata.common.dto.ExternalServiceExceptionDto;
import ch.agridata.common.exceptions.AgbVersionAlreadyExistsException;
import ch.agridata.common.exceptions.AgbVersionNotNewerException;
import ch.agridata.common.exceptions.ConsentNotGrantedException;
import ch.agridata.common.exceptions.DataProviderException;
import ch.agridata.common.exceptions.DataProviderUnavailableException;
import ch.agridata.common.exceptions.DraftLimitExceededException;
import ch.agridata.common.exceptions.ExportCapacityExhaustedException;
import ch.agridata.common.exceptions.ExportLimitExceededException;
import ch.agridata.common.exceptions.ExternalWebServiceException;
import ch.agridata.common.exceptions.InvalidStateException;
import ch.agridata.common.exceptions.LogoProcessingCapacityExhaustedException;
import ch.agridata.common.exceptions.OtpExpiredException;
import ch.agridata.common.exceptions.OtpInvalidException;
import ch.agridata.common.exceptions.OtpLockedException;
import ch.agridata.common.exceptions.OtpResendCooldownException;
import ch.agridata.common.exceptions.UidClaimMissingException;
import ch.agridata.common.exceptions.UidMissingException;
import ch.agridata.common.exceptions.UidProviderUnavailableException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import io.smallrye.config.SmallRyeConfigBuilder;
import jakarta.persistence.OptimisticLockException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Optional;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.MDC;

class ExceptionHandlerTest {

  private ExceptionHandler exceptionHandler;

  @BeforeEach
  void setUp() {
    exceptionHandler = new ExceptionHandler();
    MDC.put(REQUEST_ID_MDC_FIELD, "test-request-id");
  }

  @ParameterizedTest(name = "handleAll, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleAll(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    RuntimeException ex = new RuntimeException("something went wrong");

    Response response = exceptionHandler.handleAll(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus())
        .isEqualTo(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode());
    assertThat(dto.message()).isEqualTo("An error occurred");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.requestId()).isEqualTo("test-request-id");

    if (debug) {
      assertThat(dto.debugMessage()).isEqualTo("something went wrong");
    } else {
      assertThat(dto.debugMessage()).isNull();
    }
  }

  @Test
  void givenMissingEnvVariable_whenHandleAll_thenNoDebugMessage() {
    var config = new SmallRyeConfigBuilder()
        .addDefaultInterceptors()
        .withDefaultValue("return-debug", "${MISSING_ENV_VARIABLE}")
        .build();
    exceptionHandler.returnDebug = config.getOptionalValue("return-debug", Boolean.class);

    var dto = (ExceptionDto) exceptionHandler.handleAll(new RuntimeException("something went wrong")).getEntity();

    assertThat(dto.debugMessage()).isNull();
  }

  @ParameterizedTest(name = "handleConstraintViolation, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleConstraintViolation(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);

    ConstraintViolation<?> violation01 =
        mockConstraintViolation("test-property-01", "must not be null");
    ConstraintViolation<?> violation02 =
        mockConstraintViolation("test-property-02", "must be greater than 0");
    ConstraintViolationException ex =
        new ConstraintViolationException(Set.of(violation01, violation02));

    Response response = exceptionHandler.handleConstraintViolation(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus())
        .isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(dto.message()).isEqualTo("Validation failed");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);

    assertThat(dto.debugMessage()).isEqualTo(
        "test-property-01: must not be null, test-property-02: must be greater than 0");
  }

  @ParameterizedTest(name = "handleNotFound, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleNotFound(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    NotFoundException exception = new NotFoundException("object not found");

    Response response = exceptionHandler.handleNotFound(exception);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus())
        .isEqualTo(Response.Status.NOT_FOUND.getStatusCode());
    assertThat(dto.message()).isEqualTo("Not found");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.requestId()).isEqualTo("test-request-id");

    assertThat(dto.debugMessage()).isEqualTo("object not found");
  }

  @ParameterizedTest(name = "handleForbidden, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleForbidden(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);

    Response response = exceptionHandler.handleForbidden(new ForbiddenException("not allowed"));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.FORBIDDEN.getStatusCode());
    assertThat(dto.message()).isEqualTo("Forbidden");
    assertThat(dto.debugMessage()).isEqualTo("not allowed");
  }

  @ParameterizedTest(name = "handleWebAppException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleWebAppException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    WebApplicationException exception = new WebApplicationException("access denied");

    Response response = exceptionHandler.handleWebAppException(exception);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus())
        .isEqualTo(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode());
    assertThat(dto.message()).isEqualTo("Web exception");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.requestId()).isEqualTo("test-request-id");

    if (debug) {
      assertThat(dto.debugMessage()).isEqualTo("access denied");
    } else {
      assertThat(dto.debugMessage()).isNull();
    }
  }

  @ParameterizedTest(name = "handleConsentNotGrantedException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleConsentNotGrantedException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    ConsentNotGrantedException exception =
        new ConsentNotGrantedException("Consent not granted for producer");

    Response response = exceptionHandler.handleConsentNotGrantedException(exception);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus())
        .isEqualTo(Response.Status.FORBIDDEN.getStatusCode());
    assertThat(dto.message()).isEqualTo("Consent not granted");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.CONSENT_NOT_GRANTED);
    assertThat(dto.requestId()).isEqualTo("test-request-id");

    assertThat(dto.debugMessage()).isEqualTo("Consent not granted for producer");
  }

  @ParameterizedTest(name = "handleUidProviderUnavailableException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleUidProviderUnavailableException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    UidProviderUnavailableException exception =
        new UidProviderUnavailableException("AGIS and TVD are unavailable");

    Response response = exceptionHandler.handleUidProviderUnavailableException(exception);
    ExternalServiceExceptionDto dto = (ExternalServiceExceptionDto) response.getEntity();

    assertThat(response.getStatus())
        .isEqualTo(Response.Status.GATEWAY_TIMEOUT.getStatusCode());
    assertThat(dto.message()).isEqualTo("External auth service failed");
    assertThat(dto.status()).isEqualTo(Response.Status.GATEWAY_TIMEOUT.getStatusCode());
    assertThat(dto.type()).isEqualTo(ExceptionEnum.EXTERNAL_SERVICE_ERROR);
    assertThat(dto.requestId()).isEqualTo("test-request-id");

    if (debug) {
      assertThat(dto.debugMessage()).isEqualTo("AGIS and TVD are unavailable");
    } else {
      assertThat(dto.debugMessage()).isNull();
    }
  }

  @Test
  void handleOtpInvalidException() {
    Response response = exceptionHandler.handleOtpInvalidException(new OtpInvalidException("Invalid OTP code."));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(dto.message()).isEqualTo("OTP invalid");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.OTP_INVALID);
    assertThat(dto.debugMessage()).isEqualTo("Invalid OTP code.");
  }

  @Test
  void handleOtpLockedException() {
    Response response = exceptionHandler.handleOtpLockedException(new OtpLockedException("locked"));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(dto.message()).isEqualTo("OTP locked");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.OTP_LOCKED);
    assertThat(dto.debugMessage()).isEqualTo("locked");
  }

  @Test
  void handleOtpExpiredException() {
    Response response = exceptionHandler.handleOtpExpiredException(new OtpExpiredException("expired"));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(dto.message()).isEqualTo("OTP expired");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.OTP_EXPIRED);
    assertThat(dto.debugMessage()).isEqualTo("expired");
  }

  @Test
  void handleOtpResendCooldownException() {
    Response response = exceptionHandler.handleOtpResendCooldownException(new OtpResendCooldownException(30L));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(dto.message()).isEqualTo("OTP resend cooldown active");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.OTP_RESEND_COOLDOWN);
  }

  @Test
  void handleDraftLimitExceededException() {
    Response response = exceptionHandler.handleDraftLimitExceededException(new DraftLimitExceededException(10));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.CONFLICT.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo("Draft limit exceeded");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.DRAFT_LIMIT_EXCEEDED);
  }

  @Test
  void handleExportLimitExceededException() {
    Response response = exceptionHandler.handleExportLimitExceededException(new ExportLimitExceededException(100_001L, 100_000));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo("Export limit exceeded");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.EXPORT_LIMIT_EXCEEDED);
  }

  @Test
  void handleExportCapacityExhaustedException() {
    Response response = exceptionHandler.handleExportCapacityExhaustedException(new ExportCapacityExhaustedException(10));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.SERVICE_UNAVAILABLE.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(response.getHeaderString(HttpHeaders.RETRY_AFTER)).isEqualTo("10");
    assertThat(dto.message()).isEqualTo("Export capacity exhausted");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.EXPORT_CAPACITY_EXHAUSTED);
  }

  @Test
  void handleLogoProcessingCapacityExhaustedException() {
    Response response = exceptionHandler.handleLogoProcessingCapacityExhaustedException(
        new LogoProcessingCapacityExhaustedException(10));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.SERVICE_UNAVAILABLE.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(response.getHeaderString(HttpHeaders.RETRY_AFTER)).isEqualTo("10");
    assertThat(dto.message()).isEqualTo("Logo processing capacity exhausted");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.LOGO_PROCESSING_CAPACITY_EXHAUSTED);
  }

  @ParameterizedTest(name = "handleAgbVersionAlreadyExistsException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleAgbVersionAlreadyExistsException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);

    Response response = exceptionHandler.handleAgbVersionAlreadyExistsException(new AgbVersionAlreadyExistsException("version 1.4 exists"));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.CONFLICT.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo("AGB version already exists");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.AGB_VERSION_ALREADY_EXISTS);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo("version 1.4 exists");
  }

  @ParameterizedTest(name = "handleAgbVersionNotNewerException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleAgbVersionNotNewerException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);

    Response response = exceptionHandler.handleAgbVersionNotNewerException(new AgbVersionNotNewerException("1.0 is not newer than 1.2"));
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.CONFLICT.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo("AGB version is not newer than the current version");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.AGB_VERSION_NOT_NEWER);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo("1.0 is not newer than 1.2");
  }

  @ParameterizedTest(name = "handleValidationException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleValidationException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    ValidationException ex = new ValidationException("validation failed");

    Response response = exceptionHandler.handleBadRequest(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo("Validation failed");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo("validation failed");
  }

  @ParameterizedTest(name = "handleMismatchedInputException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleMismatchedInputException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    MismatchedInputException ex = MismatchedInputException.from((JsonParser) null, String.class, "bad input");

    Response response = exceptionHandler.handleBadRequest(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_REQUEST.getStatusCode());
    assertThat(dto.message()).isEqualTo("Validation failed");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.debugMessage()).isEqualTo(ex.getMessage());
  }

  @ParameterizedTest(name = "handleInvalidStateException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleInvalidStateException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    InvalidStateException ex = new InvalidStateException("not in state draft");

    Response response = exceptionHandler.handleInvalidStateException(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.CONFLICT.getStatusCode());
    assertThat(dto.message()).isEqualTo("Not possible in the current state");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.debugMessage()).isEqualTo("not in state draft");
  }

  @ParameterizedTest(name = "handleUidMissingException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleUidMissingException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    UidMissingException ex = new UidMissingException("uid missing for producer");

    Response response = exceptionHandler.handleUidMissingException(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_GATEWAY.getStatusCode());
    assertThat(dto.message()).isEqualTo("No UID found for this account");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.UID_MISSING);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo("uid missing for producer");
  }

  @ParameterizedTest(name = "handleUidClaimMissingException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleUidClaimMissingException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    UidClaimMissingException ex = new UidClaimMissingException("uid claim missing for consumer");

    Response response = exceptionHandler.handleUidClaimMissingException(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.FORBIDDEN.getStatusCode());
    assertThat(dto.message()).isEqualTo("No UID is assigned");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.UID_CLAIM_MISSING);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo("uid claim missing for consumer");
  }

  @ParameterizedTest(name = "handleExternalWebServiceException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleExternalWebServiceException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    ExternalWebServiceException ex = new ExternalWebServiceException("agis unreachable");

    Response response = exceptionHandler.handleExternalWebServiceException(ex);
    ExternalServiceExceptionDto dto = (ExternalServiceExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_GATEWAY.getStatusCode());
    assertThat(dto.message()).isEqualTo("External service failed");
    assertThat(dto.status()).isZero();
    assertThat(dto.type()).isEqualTo(ExceptionEnum.EXTERNAL_SERVICE_ERROR);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo(debug ? "agis unreachable" : null);
  }

  @ParameterizedTest(name = "handleOptimisticLockException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleOptimisticLockException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    OptimisticLockException ex = new OptimisticLockException("row was updated");

    Response response = exceptionHandler.handleOptimisticLockException(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.CONFLICT.getStatusCode());
    assertThat(dto.message()).isEqualTo("The object has been updated by another user. Please refresh the page.");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.GENERIC);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo(debug ? "row was updated" : null);
  }

  @Test
  void handleDataProviderException() {
    DataProviderException ex = new DataProviderException(418, "I'm a teapot");

    Response response = exceptionHandler.handleDataProviderException(ex);
    DataProviderExceptionDto dto = (DataProviderExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_GATEWAY.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo(ex.getMessage());
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.exceptionType()).isEqualTo(ExceptionEnum.DATA_PROVIDER_ERROR);
    assertThat(dto.dataProviderHttpStatus()).isEqualTo(418);
    assertThat(dto.dataProviderMessage()).isEqualTo("I'm a teapot");
  }

  @ParameterizedTest(name = "handleDataProviderUnavailableException, debug={0}")
  @ValueSource(booleans = {false, true})
  void handleDataProviderUnavailableException(boolean debug) {
    exceptionHandler.returnDebug = Optional.of(debug);
    DataProviderUnavailableException ex = new DataProviderUnavailableException("data provider unavailable");

    Response response = exceptionHandler.handleDataProviderUnavailableException(ex);
    ExceptionDto dto = (ExceptionDto) response.getEntity();

    assertThat(response.getStatus()).isEqualTo(Response.Status.BAD_GATEWAY.getStatusCode());
    assertThat(response.getMediaType()).isEqualTo(MediaType.APPLICATION_JSON_TYPE);
    assertThat(dto.message()).isEqualTo("data provider unavailable");
    assertThat(dto.type()).isEqualTo(ExceptionEnum.DATA_PROVIDER_ERROR);
    assertThat(dto.requestId()).isEqualTo("test-request-id");
    assertThat(dto.debugMessage()).isEqualTo("data provider unavailable");
  }

  private ConstraintViolation<?> mockConstraintViolation(String path, String message) {
    ConstraintViolation<Object> violation = mock(ConstraintViolation.class);
    Path propertyPath = mock(Path.class);
    when(violation.getPropertyPath()).thenReturn(propertyPath);
    when(propertyPath.toString()).thenReturn(path);
    when(violation.getMessage()).thenReturn(message);
    return violation;
  }
}
