package kr.co.ensolution.application.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.FORBIDDEN)
class ForbiddenCancelPlanServiceException : RuntimeException("구독 취소 철회를 할 수 있는 상태가 아닙니다")
