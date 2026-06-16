package kr.co.ensolution.application.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.FORBIDDEN)
class ForbiddenServiceException : RuntimeException("해당 서비스 접근 할 수 없습니다")
