package com.example.open_api_practice.controller

import com.example.open_api_practice.security.JwtUtil
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class LoginRequest(val username: String, val password: String)
data class TokenResponse(val token: String)

@Tag(name = "Auth", description = "인증 API")
@RestController
@RequestMapping("/auth")
class AuthController(
    private val jwtUtil: JwtUtil,
    private val authManager: AuthenticationManager,
) {
    @Operation(summary = "로그인 후 JWT 토큰 발급")
    @PostMapping("/login")
    fun login(@RequestBody req: LoginRequest): TokenResponse {
        authManager.authenticate(UsernamePasswordAuthenticationToken(req.username, req.password))
        return TokenResponse(jwtUtil.generate(req.username))
    }
}
