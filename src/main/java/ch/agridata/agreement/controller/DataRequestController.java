package ch.agridata.agreement.controller;

import static ch.agridata.common.openapi.ApiSubsetConstants.DATA_CONSUMER;
import static ch.agridata.common.openapi.ApiSubsetConstants.DATA_PROVIDER;
import static ch.agridata.common.openapi.ApiSubsetConstants.WEB_APP;
import static ch.agridata.common.utils.AuthenticationUtil.ADMIN_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.CONSUMER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PRODUCER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PROVIDER_ROLE;

import ch.agridata.agreement.dto.ConsentRequestConsumerViewV2Dto;
import ch.agridata.agreement.dto.ConsentRequestFundamentalViewDto;
import ch.agridata.agreement.dto.ConsentRequestOpenedDto;
import ch.agridata.agreement.dto.ConsentRequestStatusSummaryDto;
import ch.agridata.agreement.dto.DataRequestDto;
import ch.agridata.agreement.dto.DataRequestStateEnum;
import ch.agridata.agreement.dto.DataRequestTerminationResultDto;
import ch.agridata.agreement.dto.DataRequestUpdateDto;
import ch.agridata.agreement.dto.DataRequestValidRedirectUriRegexUpdateDto;
import ch.agridata.agreement.dto.OpenConsentRequestsForUidDto;
import ch.agridata.agreement.dto.OpenConsentRequestsForUidsDto;
import ch.agridata.agreement.dto.SignatureTypeEnum;
import ch.agridata.agreement.service.ConsentRequestExportService;
import ch.agridata.agreement.service.ConsentRequestOpeningService;
import ch.agridata.agreement.service.ConsentRequestQueryService;
import ch.agridata.agreement.service.DataRequestLogoService;
import ch.agridata.agreement.service.DataRequestMutationService;
import ch.agridata.agreement.service.DataRequestQueryService;
import ch.agridata.agreement.service.DataRequestSignatureTypeMutationService;
import ch.agridata.agreement.service.DataRequestStateService;
import ch.agridata.agreement.service.DataRequestTerminationRunner;
import ch.agridata.common.dto.PageResponseDto;
import ch.agridata.common.dto.ResourceQueryDto;
import ch.agridata.common.openapi.ApiSubset;
import ch.agridata.common.security.actingrole.ActingRoleHolder;
import ch.agridata.common.security.actingrole.EnableActingRoleHolder;
import ch.agridata.common.validation.UidValidation;
import io.smallrye.common.annotation.RunOnVirtualThread;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.resteasy.reactive.ResponseStatus;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.multipart.FileUpload;

/**
 * Provides endpoints for creating, updating, and querying data requests. It orchestrates validation and delegates processing to services.
 *
 * @CommentLastReviewed 2026-12-09
 */

@Path("")
@RequiredArgsConstructor
@Tag(
    name = "Data Requests",
    description = "Provides access to data requests for consumers and admins. "
        + "Consumers can create, update, submit, and retrieve their own data requests, "
        + "while admins have full access to all data requests and their associated consent requests."
)
@RunOnVirtualThread
public class DataRequestController {

  public static final String PATH_V1 = "/api/agreement/v1/data-requests";
  public static final String PATH_V2 = "/api/agreement/v2/data-requests";

  private final DataRequestLogoService dataRequestLogoService;
  private final DataRequestQueryService dataRequestQueryService;
  private final DataRequestMutationService dataRequestMutationService;
  private final DataRequestStateService dataRequestStateService;
  private final ConsentRequestQueryService consentRequestQueryService;
  private final ConsentRequestOpeningService consentRequestOpeningService;
  private final ConsentRequestExportService consentRequestExportService;
  private final ActingRoleHolder actingRoleHolder;
  private final DataRequestSignatureTypeMutationService dataRequestSignatureTypeMutationService;
  private final DataRequestTerminationRunner dataRequestTerminationRunner;

  @GET
  @ApiSubset({WEB_APP, DATA_CONSUMER, DATA_PROVIDER})
  @Path(PATH_V1)
  @Operation(
      operationId = "getDataRequests",
      description = "Retrieves a list of data requests. Admin users receive all data requests, "
          + "while consumers receive only the data requests they own."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed({CONSUMER_ROLE, ADMIN_ROLE, PROVIDER_ROLE})
  @EnableActingRoleHolder
  public List<DataRequestDto> getDataRequests() {
    return switch (actingRoleHolder.getRole()) {
      case CONSUMER -> dataRequestQueryService.getAllDataRequestsOfCurrentConsumer();
      case PROVIDER -> dataRequestQueryService.getRelevantDataRequestsForCurrentProvider();
      case ADMIN -> dataRequestQueryService.getAllNonDraftDataRequests();
      default -> throw new ForbiddenException();
    };
  }

  @GET
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}")
  @Operation(
      operationId = "getDataRequest",
      description = "Retrieves a specific data request by its ID. Accessible to admin users "
          + "or the consumer who owns the data request. "
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed({CONSUMER_ROLE, ADMIN_ROLE, PROVIDER_ROLE})
  @EnableActingRoleHolder
  public DataRequestDto getDataRequest(@PathParam("id") UUID requestId) {
    return switch (actingRoleHolder.getRole()) {
      case CONSUMER -> dataRequestQueryService.getDataRequestOfCurrentConsumer(requestId);
      case PROVIDER -> dataRequestQueryService.getDataRequestForCurrentProvider(requestId);
      case ADMIN -> dataRequestQueryService.getNonDraftDataRequest(requestId);
      default -> throw new ForbiddenException();
    };
  }

  @GET
  @ApiSubset({WEB_APP, DATA_PROVIDER, DATA_CONSUMER})
  @Path(PATH_V1 + "/{id}/consent-requests")
  @Operation(
      operationId = "getConsentRequestsOfDataRequest",
      description = "Retrieves the consent requests of a specific data request. "
          + "Accessible to the provider who owns the data request and to the consumer who owns the data request."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed({PROVIDER_ROLE, CONSUMER_ROLE})
  @EnableActingRoleHolder
  public PageResponseDto<ConsentRequestFundamentalViewDto> getConsentRequestsOfDataRequest(
      @PathParam("id") UUID dataRequestId,
      @Parameter(
          name = "lastModifiedFrom",
          description = "Only consent requests that were modified after this timestamp are returned.",
          example = "2025-01-01T09:00:00"
      )
      @QueryParam("lastModifiedFrom") @DefaultValue("1970-01-01T00:00:00") @Valid LocalDateTime lastModifiedFrom,
      @QueryParam("page") @DefaultValue("0") @Min(0) int page,
      @QueryParam("size") @DefaultValue("100") @Min(1) @Max(1000) int size,
      @Parameter(
          name = "sortBy",
          description = "Field names to sort by. Ascending by default; prefix with - for descending. "
              + "Defaults to -lastModifiedDateTime."
      )
      @QueryParam("sortBy") List<String> sortBy,
      @QueryParam("searchTerm") String searchTerm
  ) {

    var sortParams = (sortBy == null || sortBy.isEmpty()) ? List.of("-lastModifiedDateTime") : sortBy;
    var resourceQueryDto = ResourceQueryDto.builder()
        .page(page)
        .size(size)
        .sortParams(sortParams)
        .searchTerm(searchTerm)
        .build();

    return switch (actingRoleHolder.getRole()) {
      case PROVIDER -> consentRequestQueryService.getConsentRequestsOfDataRequestAndCurrentProviderAndLastModifiedFrom(
          resourceQueryDto,
          dataRequestId,
          lastModifiedFrom
      );
      case CONSUMER -> consentRequestQueryService.getConsentRequestsOfDataRequestOfCurrentConsumerAndLastModifiedFrom(
          resourceQueryDto,
          dataRequestId,
          lastModifiedFrom
      );
      default -> throw new ForbiddenException();
    };
  }

  @PUT
  @ApiSubset({WEB_APP, DATA_CONSUMER})
  @Path(PATH_V1 + "/{id}/consent-requests/{uid}/open")
  @Operation(
      operationId = "openConsentRequestsForUid",
      description = "Opens the consent requests of a single data producer UID and the given BURs for a data request: missing ones are "
          + "created, withdrawn ones are reopened, all others stay as they are. A repeated call is a no-op. "
          + "The body is optional. Without BURs, only the UID consent request is opened. "
          + "A UID consent request with BUR consent requests takes its state from them and is never reopened directly. "
          + "BURs may only be provided if the data request contains BUR-based data products, and must belong to the UID in AGIS. "
          + "Returns one entry per consent request, with how it was changed. Accessible to the consumer who owns the data request."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  @RolesAllowed(CONSUMER_ROLE)
  public List<ConsentRequestOpenedDto> openConsentRequestsForUid(
      @Parameter(description = "The UUID of the data request", example = "3da3a459-d3c2-48af-b8d0-02bc95146468")
      @PathParam("id") UUID dataRequestId,
      @Parameter(description = "The UID of the data producer", example = "CHE123456789")
      @Pattern(
          regexp = UidValidation.UID_REGEX,
          message = UidValidation.UID_FORMAT_MESSAGE
      )
      @PathParam("uid") String uid,
      @Valid OpenConsentRequestsForUidDto openConsentRequestsForUidDto
  ) {
    var burs = openConsentRequestsForUidDto == null ? List.<String>of() : openConsentRequestsForUidDto.burs();
    return consentRequestOpeningService.openConsentRequestsAsCurrentConsumer(dataRequestId, uid, burs);
  }

  @PUT
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{dataRequestId}/consent-requests/open")
  @Operation(
      operationId = "openConsentRequestsForUids",
      description = "Opens the consent requests of the given data producer UIDs for a data request, each with all its BURs in AGIS if "
          + "the data request contains BUR-based data products: missing ones are created, withdrawn ones are reopened, "
          + "all others stay as they are. "
          + "A UID consent request with BUR consent requests takes its state from them and is never reopened directly. "
          + "A repeated call is a no-op. Either all UIDs are opened or none. "
          + "Returns one entry per consent request, with how it was changed. Accessible to the data producer with access to all UIDs."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  @RolesAllowed(PRODUCER_ROLE)
  public List<ConsentRequestOpenedDto> openConsentRequestsForUids(
      @Parameter(description = "The UUID of the data request", example = "3da3a459-d3c2-48af-b8d0-02bc95146468")
      @PathParam("dataRequestId") UUID dataRequestId,
      @Valid @NotNull OpenConsentRequestsForUidsDto openConsentRequestsForUidsDto
  ) {
    return consentRequestOpeningService.openConsentRequestsAsCurrentProducer(dataRequestId, openConsentRequestsForUidsDto.uids());
  }

  @GET
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/uids/{uid}/consent-requests")
  @Operation(
      operationId = "getConsentRequestsOfDataRequestAndUid",
      description = "Retrieves the UID- and BUR-based consent requests of a specific data request for a single producer UID. "
          + "Accessible to the consumer who owns the data request."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed(CONSUMER_ROLE)
  public List<ConsentRequestFundamentalViewDto> getConsentRequestsOfDataRequestAndUid(
      @Parameter(
          description = "The UUID of the data request",
          example = "3da3a459-d3c2-48af-b8d0-02bc95146468"
      )
      @PathParam("id") UUID dataRequestId,
      @Parameter(
          description = "The UID of the data producer",
          example = "CHE123456789"
      )
      @Pattern(
          regexp = UidValidation.UID_REGEX,
          message = UidValidation.UID_FORMAT_MESSAGE
      )
      @PathParam("uid") String uid
  ) {
    return consentRequestQueryService.getConsentRequestsOfDataRequestOfCurrentConsumerAndProducerUid(dataRequestId, uid);
  }

  @GET
  @ApiSubset({DATA_CONSUMER})
  @Path(PATH_V2 + "/{id}/kt-id-p/{kt-id-p}/consent-requests")
  @Operation(
      operationId = "getConsentRequestsOfDataRequestAndKtIdPv2",
      description = "Retrieves all consent requests associated with a specific data request and kt-id-p. "
          + "Accessible to the consumer who owns the data request and for admin users."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed({CONSUMER_ROLE, ADMIN_ROLE})
  @EnableActingRoleHolder
  public List<ConsentRequestConsumerViewV2Dto> getConsentRequestsOfDataRequestAndKtIdPv2(
      @Parameter(
          description = "The UUID of the data request",
          example = "3da3a459-d3c2-48af-b8d0-02bc95146468"
      )
      @PathParam("id") UUID dataRequestId,
      @Parameter(
          description = "The kt-id-p identifier of the producer",
          example = "FLXXA0001"
      )
      @PathParam("kt-id-p") String ktIdP
  ) {
    return switch (actingRoleHolder.getRole()) {
      case CONSUMER -> consentRequestQueryService.getConsentRequestsOfDataRequestOfCurrentConsumerAndProducer(dataRequestId, ktIdP, null);
      case ADMIN -> consentRequestQueryService.getConsentRequestsOfDataRequestAndProducer(dataRequestId, ktIdP, null);
      default -> throw new ForbiddenException();
    };
  }

  @POST
  @ApiSubset({WEB_APP})
  @Path(PATH_V1)
  @Operation(
      operationId = "createDataRequestDraft",
      description = "Creates a new data request in draft status. Only accessible to users with the consumer role. "
          + "Disallows creating more than 10 draft requests per consumer."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  @ResponseStatus(RestResponse.StatusCode.CREATED)
  @RolesAllowed(CONSUMER_ROLE)
  public DataRequestDto createDataRequestDraft(@Valid DataRequestUpdateDto dataRequestDto) {
    return dataRequestMutationService.createDataRequestDraft(dataRequestDto);
  }

  @PUT()
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}")
  @Operation(
      operationId = "updateDataRequestDetails",
      description = "Updates the details of an existing data request. Only accessible to the consumer who owns the data request."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  @RolesAllowed(CONSUMER_ROLE)
  public DataRequestDto updateDataRequestDetails(
      @PathParam("id") UUID requestId,
      @Valid DataRequestUpdateDto dataRequestDto
  ) {
    return dataRequestMutationService.updateDataRequestDetails(requestId, dataRequestDto);
  }

  @DELETE
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}")
  @Operation(
      operationId = "deleteDataRequest",
      description = "Deletes a data request"
  )
  @RolesAllowed(CONSUMER_ROLE)
  public Response deleteDataRequest(@PathParam("id") UUID requestId) {
    dataRequestMutationService.deleteDataRequest(requestId);
    return Response.noContent().build();
  }

  @PUT
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/status")
  @Operation(
      operationId = "setDataRequestStatus",
      description = "sets status of data request. Only accessible to the consumer who owns the data request, "
          + "to the provider it is assigned to and to admins. Only specific transitions are allowed."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  @RolesAllowed({CONSUMER_ROLE, PROVIDER_ROLE, ADMIN_ROLE})
  @EnableActingRoleHolder
  public DataRequestDto setDataRequestStatus(
      @PathParam("id") UUID requestId,
      @Valid DataRequestStateEnum stateCode
  ) {
    return switch (actingRoleHolder.getRole()) {
      case CONSUMER -> dataRequestStateService.setStateAsConsumer(requestId, stateCode);
      case PROVIDER -> dataRequestStateService.setStateAsProvider(requestId, stateCode);
      case ADMIN -> dataRequestStateService.setStateAsAdmin(requestId, stateCode);
      default -> throw new ForbiddenException();
    };
  }

  @PUT
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/valid-redirect-uri-regex")
  @Operation(
      operationId = "updateDataRequestValidRedirectUriRegex",
      description = "Updates the valid redirect URI regex of a specific data request. Only accessible to admins."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  @RolesAllowed(ADMIN_ROLE)
  public DataRequestDto updateDataRequestValidRedirectUriRegex(
      @PathParam("id") UUID requestId,
      @Valid DataRequestValidRedirectUriRegexUpdateDto dto
  ) {
    return dataRequestMutationService.updateValidRedirectUriRegex(requestId, dto);
  }

  @PUT
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/logo")
  @Operation(
      operationId = "updateDataRequestLogo",
      description = "Updates the logo of a specific data request. Only accessible to the consumer who owns the data request, "
          + "and only while the data request is in status DRAFT, otherwise the upload is rejected with status 400. "
          + "If too many logos are processed concurrently, the upload is rejected with status 503, type "
          + "LOGO_PROCESSING_CAPACITY_EXHAUSTED and a Retry-After header."
  )
  @Consumes(MediaType.MULTIPART_FORM_DATA)
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed(CONSUMER_ROLE)
  public void updateDataRequestLogo(
      @PathParam("id") UUID requestId,
      @RestForm("logo") FileUpload logo
  ) {
    dataRequestLogoService.updateDataRequestLogo(requestId, logo);
  }

  @PUT
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/signature-type")
  @Operation(
      operationId = "setSignatureType",
      description = "Sets the type of signature (individual or collective) for the current role."
          + " Available to the consumer and provider of a data request."
  )
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed({CONSUMER_ROLE, PROVIDER_ROLE})
  @EnableActingRoleHolder
  public DataRequestDto updateSignatureType(
      @PathParam("id") UUID requestId,
      @Valid SignatureTypeEnum signatureRule
  ) {
    return switch (actingRoleHolder.getRole()) {
      case CONSUMER -> dataRequestSignatureTypeMutationService.updateSignatureTypeAsConsumer(requestId, signatureRule);
      case PROVIDER -> dataRequestSignatureTypeMutationService.updateSignatureTypeAsProvider(requestId, signatureRule);
      default -> throw new ForbiddenException();
    };
  }

  @GET
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/consent-requests/status-summary")
  @Operation(
      operationId = "getConsentRequestStatusSummaryOfDataRequest",
      description = "Retrieves KPI counts (total/open/granted/declined) of consent requests for a data request, "
          + "broken down by UID/BUR mode. Accessible to the consumer who owns the data request."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed(CONSUMER_ROLE)
  public ConsentRequestStatusSummaryDto getConsentRequestStatusSummaryOfDataRequest(@PathParam("id") UUID dataRequestId) {
    return consentRequestQueryService.getConsentRequestStatusSummaryOfDataRequestOfCurrentConsumer(dataRequestId);
  }

  @GET
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/{id}/consent-requests/export")
  @Operation(
      operationId = "exportConsentRequestsOfDataRequest",
      description = "Exports the consent requests of a data request as CSV (semicolon-separated, UTF-8 with BOM) with the columns "
          + "uid, bur, requestDate, lastChangeDate and stateCode. Consent requests of terminated UID/BUR relations are excluded. "
          + "Exports of more than 100000 consent requests are rejected with status 400 and type EXPORT_LIMIT_EXCEEDED. "
          + "If too many exports run concurrently, the export is rejected with status 503, type EXPORT_CAPACITY_EXHAUSTED and a "
          + "Retry-After header. "
          + "Accessible to the consumer who owns the data request and to admin users. Only active and paused data requests "
          + "can be exported, otherwise the export is rejected with status 400. Draft data requests are not found for admin users."
  )
  @Produces("text/csv")
  @RolesAllowed({CONSUMER_ROLE, ADMIN_ROLE})
  @EnableActingRoleHolder
  public Response exportConsentRequestsOfDataRequest(@PathParam("id") UUID dataRequestId) {
    var export = switch (actingRoleHolder.getRole()) {
      case CONSUMER -> consentRequestExportService.exportConsentRequestsOfDataRequestOfCurrentConsumerAsCsv(dataRequestId);
      case ADMIN -> consentRequestExportService.exportConsentRequestsOfDataRequestAsCsv(dataRequestId);
      default -> throw new ForbiddenException();
    };
    return Response.ok(export.content(), "text/csv; charset=UTF-8")
        .header(HttpHeaders.CONTENT_DISPOSITION, String.format("attachment; filename=\"%s\"", export.fileName()))
        .build();
  }

  @POST
  @ApiSubset({WEB_APP})
  @Path(PATH_V1 + "/termination")
  @Operation(
      operationId = "triggerDataRequestTermination",
      description = "Triggers the termination of data requests whose termination period has expired, which otherwise runs as a "
          + "scheduled nightly job, and waits for it to finish. Only accessible to administrators. The run is guarded by the same "
          + "cluster-wide advisory lock as the scheduled job, so a conflict is reported if a run is already in progress."
  )
  @Produces(MediaType.APPLICATION_JSON)
  @RolesAllowed({ADMIN_ROLE})
  public DataRequestTerminationResultDto triggerDataRequestTermination() {
    return dataRequestTerminationRunner.triggerTerminationManually();
  }
}
