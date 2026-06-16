package kr.co.ensolution.application.command

import java.time.LocalDateTime

data class UpdateServicePlanCommand(
    val planId: Long? = null,
    val isPlanCancel: Boolean? = null,
    val planEndAt: LocalDateTime? = null,
)
