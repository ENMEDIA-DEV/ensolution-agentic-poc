package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "사용자 그룹 상세 응답 DTO")
data class UserGroupDetailResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "생성일")
    val createdAt: LocalDateTime,
    @Schema(description = "수정일")
    val updatedAt: LocalDateTime,
)
