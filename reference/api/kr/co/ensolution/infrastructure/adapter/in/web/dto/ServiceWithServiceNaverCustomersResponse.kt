package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "서비스 네이버 검색 광고 응답 DTO")
data class ServiceWithServiceNaverCustomersResponse(
    @Schema(description = "서비스")
    val service: ServiceResponse,
    @Schema(description = "네이버 검색 광고 목록")
    val serviceNaverCustomers: List<ServiceNaverCustomerSimpleResponse>,
)
