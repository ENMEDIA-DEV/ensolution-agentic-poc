package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "사용자 단순 응답 DTO")
data class UserSimpleResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "사용자 그룹")
    val userGroup: UserGroupResponse?,
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "이메일")
    val email: String,
)
