package kr.co.ensolution.domain.model

import kr.co.ensolution.domain.enum.UserType
import java.time.LocalDateTime

data class User(
    val id: Long? = null,
    val userGroup: UserGroup? = null,
    val type: UserType = UserType.INDIVIDUAL,
    val username: String,
    val password: String? = null,
    val name: String,
    val email: String,
    val phone: String? = null,
    val companyName: String? = null,
    val businessNumber: String? = null,
    val representativeName: String? = null,
    val representativeEmail: String? = null,
    val representativePhone: String? = null,
    val homepageUrl: String? = null,
    val joinType: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
) {
    fun updateType(type: UserType) = copy(type = type)

    fun updateUserGroup(userGroup: UserGroup) = copy(userGroup = userGroup)

    fun updatePassword(password: String) = copy(password = password)

    fun updateName(name: String) = copy(name = name)

    fun updateEmail(email: String) = copy(email = email)

    fun updatePhone(phone: String?) = copy(phone = phone)

    fun updateCompanyName(companyName: String?) = copy(companyName = companyName)

    fun updateBusinessNumber(businessNumber: String?) = copy(businessNumber = businessNumber)

    fun updateRepresentativeName(representativeName: String?) = copy(representativeName = representativeName)

    fun updateRepresentativeEmail(representativeEmail: String?) = copy(representativeEmail = representativeEmail)

    fun updateRepresentativePhone(representativePhone: String?) = copy(representativePhone = representativePhone)

    fun updateHomepageUrl(homepageUrl: String?) = copy(homepageUrl = homepageUrl)

    fun updateJoinType(joinType: String?) = copy(joinType = joinType)

    fun softDelete() = copy(deletedAt = LocalDateTime.now())
}
