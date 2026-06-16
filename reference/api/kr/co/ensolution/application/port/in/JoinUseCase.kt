package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.JoinCommand
import kr.co.ensolution.domain.model.Jwt

interface JoinUseCase {
    fun join(command: JoinCommand): Jwt
}
