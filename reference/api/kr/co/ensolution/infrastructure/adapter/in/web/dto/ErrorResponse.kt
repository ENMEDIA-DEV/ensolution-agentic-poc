package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.util.Date

@Schema(description = "에러 응답")
data class ErrorResponse(
    @Schema(description = "시간")
    val timestamp: Date,
    @Schema(description = "상태 코드")
    val status: Int,
    @Schema(description = "에러")
    val error: String,
    @Schema(description = "메시지")
    val message: String,
    @Schema(description = "경로")
    val path: String,
)
