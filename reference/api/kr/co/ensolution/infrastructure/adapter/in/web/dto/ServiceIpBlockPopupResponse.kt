package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "서비스 방문자 차단 팝업 DTO")
data class ServiceIpBlockPopupResponse(
    val title: String,
    val content: String,
    val count: Long,
    val isActive: Boolean,
)
