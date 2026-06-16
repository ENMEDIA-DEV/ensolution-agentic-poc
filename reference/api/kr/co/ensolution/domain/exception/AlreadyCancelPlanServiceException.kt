package kr.co.ensolution.domain.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.FORBIDDEN)
class AlreadyCancelPlanServiceException : RuntimeException("이미 구독 취소된 상태 입니다")
