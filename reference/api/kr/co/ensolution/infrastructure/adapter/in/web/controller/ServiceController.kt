package kr.co.ensolution.infrastructure.adapter.`in`.web.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import kr.co.ensolution.application.port.`in`.CancelServicePlanUseCase
import kr.co.ensolution.application.port.`in`.CancelServicePlanWithdrawalUseCase
import kr.co.ensolution.application.port.`in`.CreateServiceUseCase
import kr.co.ensolution.application.port.`in`.DeleteServiceUseCase
import kr.co.ensolution.application.port.`in`.GetPagedServicesWithServiceNaverCustomersUseCase
import kr.co.ensolution.application.port.`in`.UpdateServiceManagerUseCase
import kr.co.ensolution.application.port.`in`.UpdateServicePlanUseCase
import kr.co.ensolution.application.port.`in`.UpdateServiceStorageUseCase
import kr.co.ensolution.application.port.`in`.UpdateServiceTypeUseCase
import kr.co.ensolution.application.port.`in`.UpdateServiceUseCase
import kr.co.ensolution.domain.model.Service
import kr.co.ensolution.infrastructure.adapter.`in`.web.annotation.AuthenticationService
import kr.co.ensolution.infrastructure.adapter.`in`.web.annotation.SecuredService
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.CreateService
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ErrorResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PageableRequest
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceRequest
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateService
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceManager
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServicePlan
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceType
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toModel
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toQuery
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.enum.Authority
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toAuthenticatedUser
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.model.Principal
import org.springdoc.core.annotations.ParameterObject
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.annotation.Secured
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/services")
@Tag(name = "Service", description = "Service API")
class ServiceController(
    private val createServiceUseCase: CreateServiceUseCase,
    private val updateServiceUseCase: UpdateServiceUseCase,
    private val updateServiceStorageUseCase: UpdateServiceStorageUseCase,
    private val updateServicePlanUseCase: UpdateServicePlanUseCase,
    private val cancelServicePlanUseCase: CancelServicePlanUseCase,
    private val cancelServicePlanWithdrawalUseCase: CancelServicePlanWithdrawalUseCase,
    private val deleteServiceUseCase: DeleteServiceUseCase,
    private val updateServiceManagerUseCase: UpdateServiceManagerUseCase,
    private val updateServiceTypeUseCase: UpdateServiceTypeUseCase,
    private val getPagedServicesWithServiceNaverCustomersUseCase: GetPagedServicesWithServiceNaverCustomersUseCase,
) {
    @PostMapping
    @Operation(summary = "Create service", description = "Create service")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "Created"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_ADMIN)
    fun createService(
        @RequestBody createService: CreateService,
    ): ResponseEntity<ServiceDetailResponse> =
        ResponseEntity
            .status(HttpStatus.CREATED)
            .body(createServiceUseCase.create(createService.toCommand()).toDetailResponse())

    @GetMapping
    @Operation(summary = "Get services", description = "Get services")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    fun getPagedServices(
        @ParameterObject pageableRequest: PageableRequest,
        @ParameterObject serviceRequest: ServiceRequest,
        @AuthenticationPrincipal principal: Principal,
    ) = getPagedServicesWithServiceNaverCustomersUseCase
        .getPagedServicesWithServiceNaverCustomers(
            pageableRequest.toModel(),
            serviceRequest.toQuery(),
            principal.toAuthenticatedUser(),
        ).toResponse { it.toResponse() }

    @GetMapping("/{id}")
    @Operation(summary = "Get service", description = "Get service")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getService(
        @PathVariable("id") id: Long,
        @AuthenticationService service: Service,
    ): ResponseEntity<ServiceDetailResponse> = ResponseEntity.ok(service.toDetailResponse())

    @GetMapping("/{id}/storages")
    @Operation(summary = "Get service storage", description = "Get service storage")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun getServiceStorage(
        @PathVariable("id") id: Long,
        @AuthenticationService service: Service,
    ): ResponseEntity<Map<*, *>> = ResponseEntity.ok(service.storage)

    @PatchMapping("/{id}")
    @Operation(summary = "Update service", description = "Update service")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun updateService(
        @PathVariable("id") id: Long,
        @RequestBody updateService: UpdateService,
    ): ResponseEntity<ServiceDetailResponse> =
        ResponseEntity.ok(updateServiceUseCase.update(id, updateService.toCommand()).toDetailResponse())

    @PatchMapping("/{id}/storages")
    @Operation(summary = "Update service storage", description = "Update service storage")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun updateServiceStorage(
        @PathVariable("id") id: Long,
        @RequestBody updateStorage: Map<String, Any>,
    ): ResponseEntity<Map<String, Any>> = ResponseEntity.ok(updateServiceStorageUseCase.updateStorage(id, updateStorage))

    @PatchMapping("/{id}/plans")
    @Operation(summary = "Update service plan", description = "Update service plan")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun updateServicePlan(
        @PathVariable("id") id: Long,
        @RequestBody updateServicePlan: UpdateServicePlan,
    ): ResponseEntity<ServiceDetailResponse> =
        ResponseEntity.ok(updateServicePlanUseCase.updateServicePlan(id, updateServicePlan.toCommand()).toDetailResponse())

    @PutMapping("/{id}/types")
    @Operation(summary = "Update service type", description = "Update service type")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_ADMIN)
    @SecuredService
    fun updateServiceType(
        @PathVariable("id") id: Long,
        @RequestBody updateServiceType: UpdateServiceType,
    ) = updateServiceTypeUseCase.updateServiceType(id, updateServiceType.toCommand()).toDetailResponse()

    @PutMapping("/{id}/managers")
    @Operation(summary = "Update service manager", description = "Update service manager")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_ADMIN)
    @SecuredService
    fun updateServiceManager(
        @PathVariable("id") id: Long,
        @RequestBody updateServiceManager: UpdateServiceManager,
    ) = updateServiceManagerUseCase.updateServiceManager(id, updateServiceManager.toCommand()).toDetailResponse()

    @PostMapping("/{id}/cancel-plans")
    @Operation(summary = "Cancel service plan", description = "Cancel service plan")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun cancelServicePlan(
        @PathVariable("id") id: Long,
    ): ResponseEntity<ServiceDetailResponse> = ResponseEntity.ok(cancelServicePlanUseCase.cancelServicePlan(id).toDetailResponse())

    @PostMapping("/{id}/cancel-plans/withdraws")
    @Operation(summary = "Cancel service plan withdraw", description = "Cancel service withdraw")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun cancelServicePlanWithdraw(
        @PathVariable("id") id: Long,
    ): ResponseEntity<ServiceDetailResponse> =
        ResponseEntity.ok(cancelServicePlanWithdrawalUseCase.cancelServicePlanWithdrawal(id).toDetailResponse())

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete service", description = "Delete service")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found service",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    @SecuredService
    fun deleteService(
        @PathVariable("id") id: Long,
    ): ResponseEntity<Void> {
        deleteServiceUseCase.deleteService(id)
        return ResponseEntity.ok().build()
    }
}
