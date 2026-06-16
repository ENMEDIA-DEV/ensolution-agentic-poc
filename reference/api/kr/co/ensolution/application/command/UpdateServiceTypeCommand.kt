package kr.co.ensolution.application.command

import kr.co.ensolution.domain.enum.ServiceType

data class UpdateServiceTypeCommand(
    val type: ServiceType? = null,
)
