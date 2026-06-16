package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.enum.Role
import kr.co.ensolution.domain.model.AuthenticatedUser
import kr.co.ensolution.domain.model.AuthenticatedUserRole
import kr.co.ensolution.infrastructure.adapter.`in`.web.model.Principal

fun Principal.toAuthenticatedUser() =
    AuthenticatedUser(
        id = id,
        username = username,
        name = name,
        email = email,
        userRoles =
            authorities
                .map { grantedAuthority ->
                    AuthenticatedUserRole(
                        userId = id,
                        role = Role.valueOf(grantedAuthority.authority),
                    )
                }.toSet(),
    )
