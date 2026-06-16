package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServiceIpBlockPopupCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceIpBlockPopup

fun UpdateServiceIpBlockPopup.toCommand() =
    UpdateServiceIpBlockPopupCommand(
        title = title,
        content = content,
        count = count,
        isActive = isActive,
    )
