package kr.co.ensolution.domain.model

data class ServiceWithServiceNaverCustomers(
    val service: Service,
    val serviceNaverCustomers: Set<ServiceNaverCustomer>,
)
