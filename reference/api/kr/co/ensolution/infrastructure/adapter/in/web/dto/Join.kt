package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.UserType

@Schema(description = "회원가입 DTO")
data class Join(
    @Schema(description = "유형")
    val type: UserType,
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "비밀번호")
    val password: String,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "이메일")
    val email: String,
    @Schema(description = "휴대폰 번호")
    val phone: String,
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
