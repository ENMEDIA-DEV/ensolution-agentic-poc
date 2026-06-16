package kr.co.ensolution.domain.model

import kr.co.ensolution.application.exception.ForbiddenCancelPlanServiceException
import kr.co.ensolution.application.exception.ForbiddenServiceException
import kr.co.ensolution.domain.enum.LogoSize
import kr.co.ensolution.domain.enum.Role
import kr.co.ensolution.domain.enum.ServiceTerminateType
import kr.co.ensolution.domain.enum.ServiceType
import kr.co.ensolution.domain.exception.AlreadyCancelPlanServiceException
import java.time.LocalDateTime

data class Service(
    val id: Long? = null,
    val type: ServiceType? = null,
    val manager: User? = null,
    val user: User,
    val plan: Plan,
    val isPlanCancel: Boolean = false,
    val planEndAt: LocalDateTime,
    val name: String,
    val isShowKeywordRankPrefix: Boolean = false,
    val isShowWonPrefix: Boolean = false,
    val isShowLogo: Boolean = false,
    val logoSize: LogoSize = LogoSize.SMALL,
    val isAutoIpBlock: Boolean = false,
    val autoIpBlockPeriod: Long = -1,
    val autoIpBlockAdValidCount: Long = 3,
    val autoIpBlockAdCount: Long = 3,
    val isActiveAutoIpBlockStayTime: Boolean = false,
    val autoIpBlockStayTime: Long = 0,
    val autoIpBlockStayTimeCount: Long = 3,
    val storage: Map<String, Any> = mapOf(),
    val sortOrder: Long? = null,
    val terminateType: ServiceTerminateType? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
    val serviceIpBlockPopupInfo: ServiceIpBlockPopup = ServiceIpBlockPopup(),
    val serviceIpBlockPopupWarning: ServiceIpBlockPopup = ServiceIpBlockPopup(),
    val serviceIpBlockPopupBlock: ServiceIpBlockPopup = ServiceIpBlockPopup(),
) {
    fun checkAuthority(authenticatedUser: AuthenticatedUser) =
        takeIf {
            authenticatedUser.hasRole(Role.ROLE_ADMIN) ||
                user.id == authenticatedUser.id
        } ?: throw ForbiddenServiceException()

    val isValidPlan: Boolean
        get() = planEndAt > LocalDateTime.now()

    fun updateType(type: ServiceType?) = copy(type = type)

    fun updateManager(manager: User?) = copy(manager = manager)

    fun updatePlan(plan: Plan) = copy(plan = plan)

    fun updateIsPlanCancel(isPlanCancel: Boolean) = copy(isPlanCancel = isPlanCancel)

    fun updatePlanEndAt(planEndAt: LocalDateTime) = copy(planEndAt = planEndAt)

    fun updateName(name: String) = copy(name = name)

    fun updateIsShowKeywordRankPrefix(isShowKeywordRankPrefix: Boolean) = copy(isShowKeywordRankPrefix = isShowKeywordRankPrefix)

    fun updateIsShowWonPrefix(isShowWonPrefix: Boolean) = copy(isShowWonPrefix = isShowWonPrefix)

    fun updateIsShowLogo(isShowLogo: Boolean) = copy(isShowLogo = isShowLogo)

    fun updateLogoSize(logoSize: LogoSize) = copy(logoSize = logoSize)

    fun updateIsAutoIpBlock(isAutoIpBlock: Boolean) = copy(isAutoIpBlock = isAutoIpBlock)

    fun updateAutoIpBlockPeriod(autoIpBlockPeriod: Long) = copy(autoIpBlockPeriod = autoIpBlockPeriod)

    fun updateAutoIpBlockAdValidCount(autoIpBlockAdValidCount: Long) = copy(autoIpBlockAdValidCount = autoIpBlockAdValidCount)

    fun updateAutoIpBlockAdCount(autoIpBlockAdCount: Long) = copy(autoIpBlockAdCount = autoIpBlockAdCount)

    fun updateIsActiveAutoIpBlockStayTime(isActiveAutoIpBlockStayTime: Boolean) =
        copy(isActiveAutoIpBlockStayTime = isActiveAutoIpBlockStayTime)

    fun updateAutoIpBlockStayTime(autoIpBlockStayTime: Long) = copy(autoIpBlockStayTime = autoIpBlockStayTime)

    fun updateAutoIpBlockStayTimeCount(autoIpBlockStayTimeCount: Long) = copy(autoIpBlockStayTimeCount = autoIpBlockStayTimeCount)

    fun updateStorage(storage: Map<String, Any>) = copy(storage = storage)

    fun updateSortOrder(sortOrder: Long) = copy(sortOrder = sortOrder)

    fun updateServiceIpBlockPopupInfo(serviceIpBlockPopup: ServiceIpBlockPopup) = copy(serviceIpBlockPopupInfo = serviceIpBlockPopup)

    fun updateServiceIpBlockPopupWarning(serviceIpBlockPopup: ServiceIpBlockPopup) = copy(serviceIpBlockPopupWarning = serviceIpBlockPopup)

    fun updateServiceIpBlockPopupBlock(serviceIpBlockPopup: ServiceIpBlockPopup) = copy(serviceIpBlockPopupBlock = serviceIpBlockPopup)

    fun cancelPlan(): Service {
        if (isPlanCancel) throw AlreadyCancelPlanServiceException()

        return copy(isPlanCancel = true)
    }

    fun cancelPlanWithdrawal(): Service {
        if (!isPlanCancel) throw ForbiddenCancelPlanServiceException()

        return copy(isPlanCancel = false)
    }

    fun softDelete() = copy(deletedAt = LocalDateTime.now())
}
