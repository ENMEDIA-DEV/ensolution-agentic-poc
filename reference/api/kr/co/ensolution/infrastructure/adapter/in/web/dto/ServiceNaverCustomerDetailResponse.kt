package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import kr.co.ensolution.domain.enum.ServiceNaverCustomerStatus
import java.time.LocalDateTime

data class ServiceNaverCustomerDetailResponse(
    val id: Long,
    val name: String,
    val customerId: Long,
    val apiKey: String,
    val secretKey: String,
    val isNaverAdBlock: Boolean,
    val status: ServiceNaverCustomerStatus,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)
