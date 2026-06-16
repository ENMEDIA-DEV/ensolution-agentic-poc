package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.UserWithUserRoles

fun UserWithUserRoles.toResponse() = user.toResponse()

fun UserWithUserRoles.toSimpleResponse() = user.toSimpleResponse()

fun UserWithUserRoles.toDetailResponse() = user.toDetailResponse(userRoles)
