package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.OauthTokenCommand
import kr.co.ensolution.domain.model.Jwt

interface OauthTokenUseCase {
    fun oauthToken(command: OauthTokenCommand): Jwt
}
