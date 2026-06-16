package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "플랜 설명 응답 DTO")
data class PlanDescriptionSimpleResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "이름")
    val title: String,
    @Schema(description = "생성자")
    val createdByUser: UserSimpleResponse,
    @Schema(description = "수정자")
    val updatedByUser: UserSimpleResponse,
    @Schema(description = "생성일")
    val createdAt: LocalDateTime,
    @Schema(description = "수정일")
    val updatedAt: LocalDateTime,
    @Schema(description = "순서")
    val sortOrder: Long,
)
