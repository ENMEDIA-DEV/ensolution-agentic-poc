package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.UserRole
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserRoleResponse

fun UserRole.toResponse() =
    UserRoleResponse(
        role = role,
    )
