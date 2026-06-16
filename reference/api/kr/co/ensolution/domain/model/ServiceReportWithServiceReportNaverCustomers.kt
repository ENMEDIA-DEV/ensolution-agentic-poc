package kr.co.ensolution.domain.model

data class ServiceReportWithServiceReportNaverCustomers(
    val serviceReport: ServiceReport,
    val serviceReportNaverCustomers: Set<ServiceReportNaverCustomer>,
)
