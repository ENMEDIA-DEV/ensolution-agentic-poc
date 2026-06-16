package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "플랜 응답 DTO")
data class PlanResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "플랜 분류")
    val planCategory: PlanCategorySimpleResponse,
    @Schema(description = "할인 전 가격")
    val beforePrice: Long,
    @Schema(description = "가격")
    val price: Long,
    @Schema(description = "이름")
    val title: String,
    @Schema(description = "색상")
    val color: String,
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
    @Schema(description = "사용 여부")
    val isActive: Boolean,
    @Schema(description = "설명 목록")
    val planDescriptions: Set<PlanDescriptionSimpleResponse>,
)
