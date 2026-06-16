package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.ServiceNaverCustomer
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceNaverCustomerDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceNaverCustomerResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceNaverCustomerSimpleResponse

fun ServiceNaverCustomer.toResponse() =
    ServiceNaverCustomerResponse(
        id = requireNotNull(id),
        name = name,
        customerId = customerId,
        apiKey = apiKey,
        secretKey = secretKey,
        isNaverAdBlock = isNaverAdBlock,
        status = status,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun ServiceNaverCustomer.toSimpleResponse() =
    ServiceNaverCustomerSimpleResponse(
        id = requireNotNull(id),
        name = name,
        customerId = customerId,
        status = status,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun ServiceNaverCustomer.toDetailResponse() =
    ServiceNaverCustomerDetailResponse(
        id = requireNotNull(id),
        name = name,
        customerId = customerId,
        apiKey = apiKey,
        secretKey = secretKey,
        isNaverAdBlock = isNaverAdBlock,
        status = status,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
