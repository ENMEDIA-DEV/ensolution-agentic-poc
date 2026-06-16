package kr.co.ensolution.infrastructure.adapter.`in`.web.enum

import org.springframework.security.core.GrantedAuthority

enum class Authority(
    private val authority: String,
) : GrantedAuthority {
    ;

    class ROLES {
        companion object {
            const val ROLE_USER = "ROLE_USER"
            const val ROLE_ADMIN = "ROLE_ADMIN"
        }
    }

    override fun getAuthority(): String = authority
}
