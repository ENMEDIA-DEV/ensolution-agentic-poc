package kr.co.ensolution.infrastructure.adapter.`in`.web.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import kr.co.ensolution.application.port.`in`.CreateServiceReportUseCase
import kr.co.ensolution.application.port.`in`.DeleteServiceReportUseCase
import kr.co.ensolution.application.port.`in`.DeleteServiceReportsUseCase
import kr.co.ensolution.application.port.`in`.GetPagedServiceReportsUseCase
import kr.co.ensolution.application.port.`in`.GetServiceReportSearchUseCase
import kr.co.ensolution.application.port.`in`.GetServiceReportUseCase
import kr.co.ensolution.application.port.`in`.GetServiceReportXlsxUseCase
import kr.co.ensolution.application.port.`in`.GetServiceReportsCountUseCase
import kr.co.ensolution.application.port.`in`.UpdateServiceReportUseCase
import kr.co.ensolution.infrastructure.adapter.`in`.web.annotation.SecuredService
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.CreateServiceReport
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ErrorResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PageResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PageableRequest
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportRequest
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportSearchRequest
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportSearchResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportXlsx
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceReport
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toModel
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toQuery
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toResponseEntity
import kr.co.ensolution.infrastructure.adapter.`in`.web.enum.Authority
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toResponse
import org.springdoc.core.annotations.ParameterObject
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.annotation.Secured
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/services/{service-id}/reports")
@Tag(name = "Service Report", description = "Service Report API")
class ServiceReportController(
    private val getServiceReportSearchUseCase: GetServiceReportSearchUseCase,
    private val getServiceReportXlsxUseCase: GetServiceReportXlsxUseCase,
    private val createServiceReportUseCase: CreateServiceReportUseCase,
    private val getPagedServiceReportsUseCase: GetPagedServiceReportsUseCase,
    private val getServiceReportsCountUseCase: GetServiceReportsCountUseCase,
    private val getServiceReportUseCase: GetServiceReportUseCase,
    private val updateServiceReportUseCase: UpdateServiceReportUseCase,
    private val deleteServiceReportUseCase: DeleteServiceReportUseCase,
    private val deleteServiceReportsUseCase: DeleteServiceReportsUseCase,
) {
    @PostMapping("/searches")
    @Operation(summary = "Search service report", description = "Search service report API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getServiceReportSearch(
        @PathVariable("service-id") serviceId: Long,
        @RequestBody serviceReportSearchRequest: ServiceReportSearchRequest,
    ): ResponseEntity<List<ServiceReportSearchResponse>> =
        ResponseEntity.ok(
            getServiceReportSearchUseCase.getServiceReportSearch(serviceId, serviceReportSearchRequest.toQuery()).map { it.toResponse() },
        )

    @PostMapping("/xlsx")
    @Operation(summary = "Search service report", description = "Search service report API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getServiceReportXlsx(
        @PathVariable("service-id") serviceId: Long,
        @RequestBody serviceReportXlsx: ServiceReportXlsx,
    ): ResponseEntity<ByteArray> = getServiceReportXlsxUseCase.getServiceReportXlsx(serviceId, serviceReportXlsx).toResponseEntity()

    @PostMapping
    @Operation(summary = "Create service report", description = "Create service report API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "Created"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun createServiceReport(
        @PathVariable("service-id") serviceId: Long,
        @RequestBody createServiceReport: CreateServiceReport,
    ): ResponseEntity<ServiceReportDetailResponse> =
        ResponseEntity
            .status(HttpStatus.CREATED)
            .body(createServiceReportUseCase.createServiceReport(serviceId, createServiceReport.toCommand()).toDetailResponse())

    @GetMapping
    @Operation(summary = "Get service reports", description = "Get service reports API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getPagedServiceReports(
        @PathVariable("service-id") serviceId: Long,
        @ParameterObject pageableRequest: PageableRequest,
        @ParameterObject serviceReportRequest: ServiceReportRequest,
        @RequestParam(required = false) isShowDashboard: Boolean? = null,
    ): ResponseEntity<PageResponse<ServiceReportResponse>> =
        ResponseEntity.ok(
            getPagedServiceReportsUseCase
                .getPagedServiceReports(serviceId, pageableRequest.toModel(), serviceReportRequest.toQuery())
                .toResponse { it.toResponse() },
        )

    @GetMapping("/counts")
    @Operation(summary = "Get count service reports", description = "Get count service reports API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getServiceReportsCount(
        @PathVariable("service-id") serviceId: Long,
    ): ResponseEntity<Long> = ResponseEntity.ok(getServiceReportsCountUseCase.getServiceReportsCount(serviceId))

    @GetMapping("/{id}")
    @Operation(summary = "Get service reports", description = "Get service reports API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service report",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getServiceReport(
        @PathVariable("service-id") serviceId: Long,
        @PathVariable("id") id: Long,
    ): ResponseEntity<ServiceReportDetailResponse> =
        ResponseEntity.ok(getServiceReportUseCase.getServiceReport(serviceId, id).toDetailResponse())

    @PutMapping("/{id}")
    @Operation(summary = "Update service report", description = "Update service report API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service report",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun updateServiceReport(
        @PathVariable("service-id") serviceId: Long,
        @PathVariable("id") id: Long,
        @RequestBody updateServiceReport: UpdateServiceReport,
    ): ResponseEntity<ServiceReportDetailResponse> =
        ResponseEntity.ok(
            updateServiceReportUseCase.updateServiceReport(serviceId, id, updateServiceReport.toCommand()).toDetailResponse(),
        )

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete service report", description = "Delete service report API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service report",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun deleteServiceReport(
        @PathVariable("service-id") serviceId: Long,
        @PathVariable("id") id: Long,
    ): ResponseEntity<Void> {
        deleteServiceReportUseCase.deleteServiceReport(serviceId, id)
        return ResponseEntity.ok().build()
    }

    @DeleteMapping()
    @Operation(summary = "Delete service report", description = "Delete service report API")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service report",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun deleteServiceReports(
        @PathVariable("service-id") serviceId: Long,
        @ParameterObject serviceReportRequest: ServiceReportRequest,
    ): ResponseEntity<Void> {
        deleteServiceReportsUseCase.deleteServiceReports(serviceId, serviceReportRequest.toQuery())
        return ResponseEntity.ok().build()
    }
}
