package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.User
import kr.co.ensolution.domain.model.UserRole
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserSimpleResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toResponse

fun User.toResponse() =
    UserResponse(
        id = requireNotNull(id),
        userGroup = userGroup?.toResponse(),
        username = username,
        name = name,
        email = email,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun User.toSimpleResponse() =
    UserSimpleResponse(
        id = requireNotNull(id),
        userGroup = userGroup?.toResponse(),
        username = username,
        name = name,
        email = email,
    )

fun User.toDetailResponse(userRoles: Set<UserRole>) =
    UserDetailResponse(
        id = requireNotNull(id),
        userRoles = userRoles.map { it.toResponse() },
        userGroup = userGroup?.toResponse(),
        type = type,
        username = username,
        name = name,
        email = email,
        phone = phone,
        companyName = companyName,
        businessNumber = businessNumber,
        representativeName = representativeName,
        representativeEmail = representativeEmail,
        representativePhone = representativePhone,
        homepageUrl = homepageUrl,
        joinType = joinType,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
