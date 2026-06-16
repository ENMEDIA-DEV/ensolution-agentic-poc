package kr.co.ensolution.domain.model

import kr.co.ensolution.domain.enum.ServiceNaverCustomerStatus
import java.time.LocalDateTime

data class ServiceNaverCustomer(
    val id: Long? = null,
    val service: Service,
    val name: String,
    val customerId: Long,
    val apiKey: String,
    val secretKey: String,
    val isNaverAdBlock: Boolean,
    val status: ServiceNaverCustomerStatus = ServiceNaverCustomerStatus.READY,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun updateName(name: String) = copy(name = name)

    fun updateCustomerId(customerId: Long) = copy(customerId = customerId)

    fun updateApiKey(apiKey: String) = copy(apiKey = apiKey)

    fun updateSecretKey(secretKey: String) = copy(secretKey = secretKey)

    fun updateIsNaverAdBlock(isNaverAdBlock: Boolean) = copy(isNaverAdBlock = isNaverAdBlock)

    fun updateStatus(status: ServiceNaverCustomerStatus) = copy(status = status)

    fun syncSuccess() = copy(status = ServiceNaverCustomerStatus.SUCCESS)

    fun syncFailure() = copy(status = ServiceNaverCustomerStatus.ERROR)
}
