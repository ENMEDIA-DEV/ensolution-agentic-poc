package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.ServiceReportWithServiceReportNaverCustomers

fun ServiceReportWithServiceReportNaverCustomers.toDetailResponse() = serviceReport.toDetailResponse(serviceReportNaverCustomers)
