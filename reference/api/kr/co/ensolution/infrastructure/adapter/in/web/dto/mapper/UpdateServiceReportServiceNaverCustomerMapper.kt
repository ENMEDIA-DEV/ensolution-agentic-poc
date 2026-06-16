package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServiceReportServiceNaverCustomerCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceReportServiceNaverCustomer

fun UpdateServiceReportServiceNaverCustomer.toCommand() =
    UpdateServiceReportServiceNaverCustomerCommand(
        serviceNaverCustomerId = serviceNaverCustomerId,
        bizmoneyOrder = bizmoneyOrder,
        exhaustOrder = exhaustOrder,
    )
