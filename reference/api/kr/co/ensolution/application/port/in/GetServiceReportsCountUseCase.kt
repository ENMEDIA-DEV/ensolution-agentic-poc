package kr.co.ensolution.application.port.`in`

interface GetServiceReportsCountUseCase {
    fun getServiceReportsCount(serviceId: Long): Long
}
