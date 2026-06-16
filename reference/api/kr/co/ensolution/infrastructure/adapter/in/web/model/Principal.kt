package kr.co.ensolution.infrastructure.adapter.`in`.web.model

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

class Principal(
    val id: Long,
    private val username: String,
    private val password: String? = null,
    val name: String,
    val email: String,
    private val authorities: Collection<GrantedAuthority>,
) : UserDetails {
    override fun getAuthorities() = authorities

    override fun getPassword() = password

    override fun getUsername() = username

    fun hasAuthority(authority: GrantedAuthority) = authorities.contains(authority)
}
