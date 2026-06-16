package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.ServiceType
import java.time.LocalDateTime

@Schema(description = "서비스 응답 DTO")
data class ServiceResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "유형")
    val type: ServiceType?,
    @Schema(description = "담당자")
    val manager: UserSimpleResponse?,
    @Schema(description = "사용자")
    val user: UserSimpleResponse,
    @Schema(description = "플랜")
    val plan: PlanSimpleResponse?,
    @Schema(description = "플랜 취소 여부")
    val isPlanCancel: Boolean,
    @Schema(description = "플랜 종료일")
    val planEndAt: LocalDateTime?,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "생성일")
    val createdAt: LocalDateTime,
    @Schema(description = "수정일")
    val updatedAt: LocalDateTime,
)
