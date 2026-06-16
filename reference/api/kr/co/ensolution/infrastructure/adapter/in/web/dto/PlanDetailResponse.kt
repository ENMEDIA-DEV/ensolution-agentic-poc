package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "플랜 상세 DTO")
data class PlanDetailResponse(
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
    @Schema(description = "pv")
    val pv: Long,
    @Schema(description = "월 최대 키워드 검색 개수")
    val monthlyMaxKeywordSearchCount: Long,
    @Schema(description = "월 최대 자동 입찰 개수")
    val monthlyMaxAutomaticBiddingCount: Long,
    @Schema(description = "최대 키워드 추적 개수")
    val maxKeywordTrackCount: Long,
    @Schema(description = "최대 다차원 보고서 개수")
    val maxReportCount: Long,
    @Schema(description = "최대 키워드 보고서 개수")
    val maxKeywordReportCount: Long,
    @Schema(description = "최대 네이버 검색 광고 계정 개수")
    val maxNaverCustomerCount: Long,
    @Schema(description = "최대 구글 광고 계정 개수")
    val maxGoogleAdsCount: Long,
    @Schema(description = "최대 카카오 비즈니스 계정 개수")
    val maxKakaoBusinessCount: Long,
    @Schema(description = "최대 카카오톡 계정 개수")
    val maxServiceKakaoTalksCount: Long,
    @Schema(description = "최대 SMS 계정 개수")
    val maxServiceSmsesCount: Long,
    @Schema(description = "자동 입찰 설정")
    val automaticBiddingConfig: AutomaticBiddingConfigResponse,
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
