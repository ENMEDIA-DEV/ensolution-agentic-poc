package kr.co.ensolution.application.command

import kr.co.ensolution.domain.enum.ServiceType

data class CreateServiceCommand(
    val type: ServiceType? = null,
    val managerId: Long? = null,
    val userId: Long,
    val name: String,
    val planId: Long,
    val monthlyPeriod: Long,
)
