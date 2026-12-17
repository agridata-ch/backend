package ch.agridata.common;

import static ch.agridata.common.filters.PreSecurityMdcFilter.REQUEST_ID_MDC_FIELD;

import ch.agridata.common.dto.DataProviderExceptionDto;
import ch.agridata.common.dto.ExceptionDto;
import ch.agridata.common.dto.ExceptionEnum;
import ch.agridata.common.dto.ExternalServiceExceptionDto;
import ch.agridata.common.exceptions.AgbVersionAlreadyExistsException;
import ch.agridata.common.exceptions.AgbVersionNotNewerException;
import ch.agridata.common.exceptions.ConsentNotGrantedException;
import ch.agridata.common.exceptions.ContractTemplateOutdatedException;
import ch.agridata.common.exceptions.DataProviderException;
import ch.agridata.common.exceptions.DataProviderUnavailableException;
import ch.agridata.common.exceptions.ExportCapacityExhaustedException;
import ch.agridata.common.exceptions.ExportLimitExceededException;
import ch.agridata.common.exceptions.ExternalWebServiceException;
import ch.agridata.common.exceptions.LogoProcessingCapacityExhaustedException;
import ch.agridata.common.exceptions.OtpExpiredException;
import ch.agridata.common.exceptions.OtpInvalidException;
import ch.agridata.common.exceptions.OtpLockedException;
import ch.agridata.common.exceptions.OtpResendCooldownException;
import ch.agridata.common.exceptions.UidClaimMissingException;
import ch.agridata.common.exceptions.UidMissingException;
import ch.agridata.common.exceptions.UidProviderUnavailableException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.OptimisticLockException;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import org.slf4j.MDC;

/**
 * Handles exceptions throughout the application and returns appropriate HTTP responses with detailed messages.
 *
 * @CommentLastReviewed 2026-10-02
 */

@ApplicationScoped
@Slf4j
public class ExceptionHandler {

  private static final String DEFAULT_EXCEPTION_MESSAGE = "An error occurred";

  @ConfigProperty(name = "agridata.exception-handling.return-debug")
  boolean returnDebug;

  @ServerExceptionMapper(Throwable.class)
  public Response handleAll(Throwable ex) {
    log.error("Exception: {}", ex.getMessage(), ex);
    return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(ValidationException.class)
  public Response handleValidationException(ValidationException ex) {
    log.warn("ValidationException: {}", ex.getMessage(), ex);
    return Response.status(Response.Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(MismatchedInputException.class)
  public Response handleValidationException(MismatchedInputException ex) {
    log.warn("MismatchedInputException: {}", ex.getMessage(), ex);
    return Response.status(Response.Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(IllegalArgumentException.class)
  public Response handleIllegalArgumentException(IllegalArgumentException ex) {
    log.warn("IllegalArgumentException: {}", ex.getMessage(), ex);
    return Response.status(Response.Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(IllegalStateException.class)
  public Response handleIllegalStateException(IllegalStateException ex) {
    log.warn("IllegalStateException: {}", ex.getMessage(), ex);
    return Response.status(Response.Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(UidMissingException.class)
  public Response handleUidMissingException(UidMissingException ex) {
    log.warn("UidMissingException: {}", ex.getMessage());
    return Response.status(Status.BAD_GATEWAY)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage(), ExceptionEnum.UID_MISSING))
        .build();
  }

  @ServerExceptionMapper(UidClaimMissingException.class)
  public Response handleUidClaimMissingException(UidClaimMissingException ex) {
    log.warn("UidClaimMissingException: {}", ex.getMessage(), ex);
    return Response.status(Status.FORBIDDEN)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(DEFAULT_EXCEPTION_MESSAGE, ex.getMessage(), ExceptionEnum.UID_CLAIM_MISSING))
        .build();
  }

  @ServerExceptionMapper(ConsentNotGrantedException.class)
  public Response handleConsentNotGrantedException(ConsentNotGrantedException ex) {
    log.warn("ConsentNotGrantedException: {}", ex.getMessage());
    return Response.status(Status.FORBIDDEN)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("Consent not granted", ex.getMessage(), ExceptionEnum.CONSENT_NOT_GRANTED))
        .build();
  }

  @ServerExceptionMapper(OtpInvalidException.class)
  public Response handleOtpInvalidException(OtpInvalidException ex) {
    log.warn("OtpInvalidException: {}", ex.getMessage());
    return Response.status(Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("OTP invalid", ex.getMessage(), ExceptionEnum.OTP_INVALID))
        .build();
  }

  @ServerExceptionMapper(OtpLockedException.class)
  public Response handleOtpLockedException(OtpLockedException ex) {
    log.warn("OtpLockedException: {}", ex.getMessage());
    return Response.status(Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("OTP locked", ex.getMessage(), ExceptionEnum.OTP_LOCKED))
        .build();
  }

  @ServerExceptionMapper(OtpExpiredException.class)
  public Response handleOtpExpiredException(OtpExpiredException ex) {
    log.warn("OtpExpiredException: {}", ex.getMessage());
    return Response.status(Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("OTP expired", ex.getMessage(), ExceptionEnum.OTP_EXPIRED))
        .build();
  }

  @ServerExceptionMapper(OtpResendCooldownException.class)
  public Response handleOtpResendCooldownException(OtpResendCooldownException ex) {
    log.warn("OtpResendCooldownException: retryAfterSeconds={}", ex.getRetryAfterSeconds());
    return Response.status(Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("OTP resend cooldown active", ex.getMessage(), ExceptionEnum.OTP_RESEND_COOLDOWN))
        .build();
  }

  @ServerExceptionMapper(ExportLimitExceededException.class)
  public Response handleExportLimitExceededException(ExportLimitExceededException ex) {
    log.warn("ExportLimitExceededException: {}", ex.getMessage());
    return Response.status(Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("Export limit exceeded", ex.getMessage(), ExceptionEnum.EXPORT_LIMIT_EXCEEDED))
        .build();
  }

  @ServerExceptionMapper(ExportCapacityExhaustedException.class)
  public Response handleExportCapacityExhaustedException(ExportCapacityExhaustedException ex) {
    log.warn("ExportCapacityExhaustedException: {}", ex.getMessage());
    return Response.status(Status.SERVICE_UNAVAILABLE)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .header(HttpHeaders.RETRY_AFTER, ex.getRetryAfterSeconds())
        .entity(createResponse("Export capacity exhausted", ex.getMessage(), ExceptionEnum.EXPORT_CAPACITY_EXHAUSTED))
        .build();
  }

  @ServerExceptionMapper(LogoProcessingCapacityExhaustedException.class)
  public Response handleLogoProcessingCapacityExhaustedException(LogoProcessingCapacityExhaustedException ex) {
    log.warn("LogoProcessingCapacityExhaustedException: {}", ex.getMessage());
    return Response.status(Status.SERVICE_UNAVAILABLE)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .header(HttpHeaders.RETRY_AFTER, ex.getRetryAfterSeconds())
        .entity(createResponse("Logo processing capacity exhausted", ex.getMessage(),
            ExceptionEnum.LOGO_PROCESSING_CAPACITY_EXHAUSTED))
        .build();
  }

  @ServerExceptionMapper(AgbVersionAlreadyExistsException.class)
  public Response handleAgbVersionAlreadyExistsException(AgbVersionAlreadyExistsException ex) {
    log.warn("AgbVersionAlreadyExistsException: {}", ex.getMessage());
    return Response.status(Status.CONFLICT)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("AGB version already exists", ex.getMessage(), ExceptionEnum.AGB_VERSION_ALREADY_EXISTS))
        .build();
  }

  @ServerExceptionMapper(AgbVersionNotNewerException.class)
  public Response handleAgbVersionNotNewerException(AgbVersionNotNewerException ex) {
    log.warn("AgbVersionNotNewerException: {}", ex.getMessage());
    return Response.status(Status.CONFLICT)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("AGB version is not newer than the current version", ex.getMessage(), ExceptionEnum.AGB_VERSION_NOT_NEWER))
        .build();
  }

  @ServerExceptionMapper(ContractTemplateOutdatedException.class)
  public Response handleContractTemplateOutdatedException(ContractTemplateOutdatedException ex) {
    log.warn("ContractTemplateOutdatedException: {}", ex.getMessage());
    return Response.status(Status.CONFLICT)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("Contract template is outdated", ex.getMessage(), ExceptionEnum.CONTRACT_TEMPLATE_OUTDATED))
        .build();
  }

  @ServerExceptionMapper(ConstraintViolationException.class)
  public Response handleConstraintViolation(ConstraintViolationException ex) {
    String violations = ex.getConstraintViolations().stream()
        .map(violation -> violation.getPropertyPath().toString() + ": " + violation.getMessage())
        .sorted()
        .collect(Collectors.joining(", "));

    log.warn(
        "ConstraintViolationException, violations: {}, exception: {}", violations,
        ex.getMessage()
    );
    return Response.status(Response.Status.BAD_REQUEST)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("Validation failed", violations))
        .build();
  }

  @ServerExceptionMapper(NotFoundException.class)
  public Response handleNotFound(NotFoundException ex) {
    log.warn("NotFoundException: {}", ex.getMessage(), ex);
    return Response.status(Response.Status.NOT_FOUND)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("NOT_FOUND", ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(WebApplicationException.class)
  public Response handleWebAppException(WebApplicationException ex) {
    log.error("WebApplicationException: {}", ex.getMessage(), ex);
    return Response.status(ex.getResponse().getStatus())
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse("Web exception", ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(ExternalWebServiceException.class)
  public Response handleExternalWebServiceException(ExternalWebServiceException ex) {
    log.error("ExternalWebServiceException: {}", ex.getMessage(), ex);
    return Response.status(Status.BAD_GATEWAY)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createExternalServiceFailedResponse("External service failed", 0, ex.getMessage()))
        .build();
  }

  @ServerExceptionMapper(UidProviderUnavailableException.class)
  public Response handleUidProviderUnavailableException(UidProviderUnavailableException ex) {
    log.error("ExternalWebServiceException: {}", ex.getMessage(), ex);
    return Response.status(Status.GATEWAY_TIMEOUT)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createExternalServiceFailedResponse(
            "External auth service failed",
            Status.GATEWAY_TIMEOUT.getStatusCode(),
            ex.getMessage()
        ))
        .build();
  }

  @ServerExceptionMapper(OptimisticLockException.class)
  public Response handleOptimisticLockException(OptimisticLockException ex) {
    log.warn("OptimisticLockException: {}", ex.getMessage());

    return Response.status(Response.Status.CONFLICT)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(
            "The object has been updated by another user. Please refresh the page.",
            ex.getMessage()
        ))
        .build();
  }

  @ServerExceptionMapper(DataProviderException.class)
  public Response handleDataProviderException(DataProviderException ex) {
    log.error("DataProviderException: upstream status={} providerMessage={}",
        ex.getDataProviderHttpStatus(), ex.getDataProviderMessage(), ex);
    return Response.status(Status.BAD_GATEWAY)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(new DataProviderExceptionDto(
            ex.getMessage(),
            MDC.get(REQUEST_ID_MDC_FIELD),
            ExceptionEnum.DATA_PROVIDER_ERROR,
            ex.getDataProviderHttpStatus(),
            ex.getDataProviderMessage()
        )).build();
  }

  @ServerExceptionMapper(DataProviderUnavailableException.class)
  public Response handleDataProviderUnavailableException(DataProviderUnavailableException ex) {
    log.warn("DataProviderUnavailableException: {}", ex.getMessage());
    return Response.status(Status.BAD_GATEWAY)
        .type(MediaType.APPLICATION_JSON_TYPE)
        .entity(createResponse(ex.getMessage(), ex.getMessage(), ExceptionEnum.DATA_PROVIDER_ERROR))
        .build();
  }

  private ExceptionDto createResponse(String message, String debugMessage) {
    return createResponse(message, debugMessage, ExceptionEnum.GENERIC);
  }

  private ExceptionDto createResponse(String message, String debugMessage, ExceptionEnum type) {
    var errorBuilder = ExceptionDto.builder()
        .message(message)
        .type(type)
        .requestId(MDC.get(REQUEST_ID_MDC_FIELD));
    if (returnDebug) {
      errorBuilder.debugMessage(debugMessage);
    }
    return errorBuilder.build();
  }

  private ExternalServiceExceptionDto createExternalServiceFailedResponse(String message, int status, String debugMessage) {
    var errorBuilder = ExternalServiceExceptionDto.builder()
        .message(message)
        .status(status)
        .type(ExceptionEnum.EXTERNAL_SERVICE_ERROR)
        .requestId(MDC.get(REQUEST_ID_MDC_FIELD));
    if (returnDebug) {
      errorBuilder.debugMessage(debugMessage);
    }
    return errorBuilder.build();
  }

}
