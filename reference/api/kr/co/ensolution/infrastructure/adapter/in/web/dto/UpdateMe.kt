package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "수정 DTO")
data class UpdateMe(
    @Schema(description = "비밀번호")
    val password: String? = null,
    @Schema(description = "이름")
    val name: String? = null,
    @Schema(description = "이메일")
    val email: String? = null,
    @Schema(description = "휴대폰 번호")
    val phone: String? = null,
    @Schema(description = "회사명")
    val companyName: String? = null,
    @Schema(description = "사업자 등록 번호")
    val businessNumber: String? = null,
    @Schema(description = "담당자 이름")
    val representativeName: String? = null,
    @Schema(description = "담당자 이메일")
    val representativeEmail: String? = null,
    @Schema(description = "담당자 휴대폰 번호")
    val representativePhone: String? = null,
    @Schema(description = "홈페이지 URL")
    val homepageUrl: String? = null,
    @Schema(description = "가입 유형")
    val joinType: String? = null,
)
