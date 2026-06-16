package kr.co.ensolution.infrastructure.adapter.`in`.web.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import kr.co.ensolution.application.port.`in`.FindPasswordAuthenticateUseCase
import kr.co.ensolution.application.port.`in`.FindPasswordUseCase
import kr.co.ensolution.application.port.`in`.FindUsernameUseCase
import kr.co.ensolution.application.port.`in`.GetMeUseCase
import kr.co.ensolution.application.port.`in`.JoinUseCase
import kr.co.ensolution.application.port.`in`.LoginUseCase
import kr.co.ensolution.application.port.`in`.LogoutUseCase
import kr.co.ensolution.application.port.`in`.OauthGoogleUseCase
import kr.co.ensolution.application.port.`in`.OauthTokenUseCase
import kr.co.ensolution.application.port.`in`.PasswordChangeUseCase
import kr.co.ensolution.application.port.`in`.UpdateMeUseCase
import kr.co.ensolution.application.port.`in`.WithdrawalUseCase
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ErrorResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.FindPassword
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.FindPasswordAuthenticate
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.FindUsername
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.Join
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.JwtResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.Login
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.Logout
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.OauthGoogle
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.OauthToken
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PasswordChange
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateMe
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UserDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.enum.Authority
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toAuthenticatedUser
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.model.Principal
import org.springdoc.core.annotations.ParameterObject
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.annotation.Secured
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "Auth API")
class AuthController(
    private val getMeUseCase: GetMeUseCase,
    private val updateMeUseCase: UpdateMeUseCase,
    private val withdrawalUseCase: WithdrawalUseCase,
    private val loginUseCase: LoginUseCase,
    private val joinUseCase: JoinUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val findUsernameUseCase: FindUsernameUseCase,
    private val findPasswordUseCase: FindPasswordUseCase,
    private val findPasswordAuthenticateUseCase: FindPasswordAuthenticateUseCase,
    private val passwordChangeUseCase: PasswordChangeUseCase,
    private val oauthTokenUseCase: OauthTokenUseCase,
    private val oauthGoogleUseCase: OauthGoogleUseCase,
) {
    @GetMapping("/me")
    @Operation(summary = "Get me", description = "Get me")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    fun getMe(
        @AuthenticationPrincipal principal: Principal,
    ): ResponseEntity<UserDetailResponse> =
        ResponseEntity.ok(
            getMeUseCase
                .getMe(principal.toAuthenticatedUser())
                .toDetailResponse(),
        )

    @PatchMapping("/me")
    @Operation(summary = "Update me", description = "Update me")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    fun updateMe(
        @AuthenticationPrincipal principal: Principal,
        @RequestBody updateMe: UpdateMe,
    ): ResponseEntity<UserDetailResponse> =
        ResponseEntity.ok(
            updateMeUseCase
                .updateMe(
                    updateMe.toCommand(),
                    principal.toAuthenticatedUser(),
                ).toDetailResponse(),
        )

    @DeleteMapping("/withdrawals")
    @Operation(summary = "Delete me", description = "Delete me")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    fun withdrawal(
        @AuthenticationPrincipal principal: Principal,
    ) = withdrawalUseCase.withdrawal(principal.toAuthenticatedUser())

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Login user")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "403",
                description = "Incorrect password",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun login(
        @RequestBody login: Login,
    ): ResponseEntity<JwtResponse> = ResponseEntity.ok(loginUseCase.login(login.toCommand()).toResponse())

    @PostMapping("/join")
    @Operation(summary = "Join", description = "Join user")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "Created"),
            ApiResponse(
                responseCode = "403",
                description = "Already exists user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun join(
        @RequestBody join: Join,
    ): ResponseEntity<JwtResponse> =
        ResponseEntity
            .status(HttpStatus.CREATED)
            .body(joinUseCase.join(join.toCommand()).toResponse())

    @PostMapping("/logout")
    @Operation(summary = "Logout", description = "Logout user")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found refresh token",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    @Secured(Authority.ROLES.ROLE_USER)
    fun logout(
        @AuthenticationPrincipal principal: Principal,
        @RequestBody logout: Logout,
    ): ResponseEntity<Void> {
        logoutUseCase.logout(logout.toCommand(), principal.toAuthenticatedUser())

        return ResponseEntity.ok().build()
    }

    @PostMapping("/find/username")
    @Operation(summary = "Find username", description = "Find username")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun findUsername(
        @RequestBody findUsername: FindUsername,
    ): ResponseEntity<String> = ResponseEntity.ok(findUsernameUseCase.findUsername(findUsername.toCommand()))

    @PostMapping("/find/password")
    @Operation(summary = "Find password", description = "Find password")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun findPassword(
        @RequestBody findPassword: FindPassword,
    ): ResponseEntity<String> = ResponseEntity.ok(findPasswordUseCase.findPassword(findPassword.toCommand()))

    @PostMapping("/find/password/authenticate")
    @Operation(summary = "Find password authenticate", description = "Find password authenticate")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "404",
                description = "Not found authenticate code",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun findPasswordAuthenticate(
        @RequestBody findPasswordAuthenticate: FindPasswordAuthenticate,
    ): ResponseEntity<Void> {
        findPasswordAuthenticateUseCase.findPasswordAuthenticate(findPasswordAuthenticate.toCommand())

        return ResponseEntity.ok().build()
    }

    @PostMapping("/password-change")
    @Operation(summary = "Password change", description = "Password change")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "403",
                description = "Unauthenticated code",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "404",
                description = "Not found user",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
            ApiResponse(
                responseCode = "404",
                description = "Not found authenticate code",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun passwordChange(
        @RequestBody passwordChange: PasswordChange,
    ): ResponseEntity<UserDetailResponse> =
        ResponseEntity.ok(passwordChangeUseCase.passwordChange(passwordChange.toCommand()).toDetailResponse())

    @PostMapping("/oauth/token")
    @Operation(summary = "Oauth token", description = "Oauth Token")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "OK"),
            ApiResponse(
                responseCode = "404",
                description = "Not found refresh token",
                content = [Content(schema = Schema(ErrorResponse::class))],
            ),
        ],
    )
    fun oauthToken(
        @RequestBody oauthToken: OauthToken,
    ): ResponseEntity<JwtResponse> = ResponseEntity.ok(oauthTokenUseCase.oauthToken(oauthToken.toCommand()).toResponse())

    @GetMapping("/oauth/google")
    @Operation(summary = "Google login", description = "Google login")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "301", description = "OK"),
        ],
    )
    fun oauthGoogle(
        @ParameterObject oauthGoogle: OauthGoogle,
    ): ResponseEntity<Void> =
        ResponseEntity
            .status(HttpStatus.MOVED_PERMANENTLY)
            .headers(
                HttpHeaders().apply {
                    location = oauthGoogleUseCase.oauthGoogle(oauthGoogle.toCommand())
                },
            ).build()
}
