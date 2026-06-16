package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.LoginCommand
import kr.co.ensolution.domain.model.Jwt

interface LoginUseCase {
    fun login(command: LoginCommand): Jwt
}
