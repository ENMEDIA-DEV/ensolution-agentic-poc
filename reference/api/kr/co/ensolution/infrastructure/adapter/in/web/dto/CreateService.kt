package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.ServiceType

@Schema(description = "서비스 생성 DTO")
data class CreateService(
    @Schema(description = "유형")
    val type: ServiceType? = null,
    @Schema(description = "담당자 키")
    val managerId: Long? = null,
    @Schema(description = "사용자 키")
    val userId: Long,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "플랜 키")
    val planId: Long,
    @Schema(description = "월 기간")
    val monthlyPeriod: Long,
)
