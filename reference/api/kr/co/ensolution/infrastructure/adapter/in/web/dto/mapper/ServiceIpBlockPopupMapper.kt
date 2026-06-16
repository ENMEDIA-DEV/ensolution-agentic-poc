package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.ServiceIpBlockPopup
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceIpBlockPopupResponse

fun ServiceIpBlockPopup.toResponse() =
    ServiceIpBlockPopupResponse(
        title = title,
        content = content,
        count = count,
        isActive = isActive,
    )
