package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.UserGroup
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserGroupDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserGroupResponse

fun UserGroup.toResponse() =
    UserGroupResponse(
        id = requireNotNull(id),
        name = name,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun UserGroup.toDetailResponse() =
    UserGroupDetailResponse(
        id = requireNotNull(id),
        name = name,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
