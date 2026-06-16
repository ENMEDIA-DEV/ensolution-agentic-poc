package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "서비스 담당자 수정 DTO")
data class UpdateServiceManager(
    @Schema(description = "담당자 키")
    val managerId: Long? = null,
)
