package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.OauthGoogleCommand
import java.net.URI

interface OauthGoogleUseCase {
    fun oauthGoogle(command: OauthGoogleCommand): URI
}
