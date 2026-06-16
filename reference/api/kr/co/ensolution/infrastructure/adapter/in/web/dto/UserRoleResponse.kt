package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.Role

@Schema(description = "사용자 권한 응답 DTO")
data class UserRoleResponse(
    @Schema(description = "권한")
    val role: Role,
)
