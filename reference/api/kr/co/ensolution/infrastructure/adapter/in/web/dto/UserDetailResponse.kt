package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.UserType
import java.time.LocalDateTime

@Schema(description = "사용자 상세 응답 DTO")
data class UserDetailResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "권한 목록")
    val userRoles: List<UserRoleResponse>,
    @Schema(description = "유형")
    val type: UserType,
    @Schema(description = "사용자 그룹")
    val userGroup: UserGroupResponse?,
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "이메일")
    val email: String,
    @Schema(description = "휴대폰 번호")
    val phone: String?,
    @Schema(description = "회사명")
    val companyName: String?,
    @Schema(description = "사업자 등록 번호")
    val businessNumber: String?,
    @Schema(description = "담당자 이름")
    val representativeName: String?,
    @Schema(description = "담당자 이메일")
    val representativeEmail: String?,
    @Schema(description = "담당자 휴대폰 번호")
    val representativePhone: String?,
    @Schema(description = "홈페이지 URL")
    val homepageUrl: String?,
    @Schema(description = "가입 유형")
    val joinType: String?,
    @Schema(description = "생성일")
    val createdAt: LocalDateTime,
    @Schema(description = "수정일")
    val updatedAt: LocalDateTime,
)
