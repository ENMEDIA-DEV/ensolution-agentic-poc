package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.CreateServiceReportNaverCustomerCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.CreateServiceReportNaverCustomer

fun CreateServiceReportNaverCustomer.toCommand() =
    CreateServiceReportNaverCustomerCommand(
        serviceNaverCustomerId = serviceNaverCustomerId,
        bizmoneyOrder = bizmoneyOrder,
        exhaustOrder = exhaustOrder,
    )
