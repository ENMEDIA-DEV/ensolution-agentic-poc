package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportXlsx
import org.springframework.web.multipart.MultipartFile

interface GetServiceReportXlsxUseCase {
    fun getServiceReportXlsx(
        serviceId: Long,
        xlsx: ServiceReportXlsx,
    ): MultipartFile
}
