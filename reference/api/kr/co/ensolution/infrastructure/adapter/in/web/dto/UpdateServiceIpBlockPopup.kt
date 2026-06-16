package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "서비스 방문자 차단 수정 DTO")
data class UpdateServiceIpBlockPopup(
    val title: String? = null,
    val content: String? = null,
    val count: Long? = null,
    val isActive: Boolean? = null,
)
