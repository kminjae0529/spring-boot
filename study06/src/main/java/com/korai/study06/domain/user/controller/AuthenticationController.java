package com.korai.study06.domain.user.controller;

import com.korai.study06.domain.user.dto.AccessTokenResponse;
import com.korai.study06.domain.user.dto.LoginRequest;
import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.domain.user.dto.TokenPair;
import com.korai.study06.domain.user.service.AuthenticationService;
import com.korai.study06.global.response.ApiResponse;
import com.korai.study06.global.utill.jwt.JwtProperties;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;
    private final JwtProperties jwtProperties;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<?>> signup(@Valid @RequestBody SignupRequest signupRequest) {
        authenticationService.signup(signupRequest);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AccessTokenResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        TokenPair tokens = authenticationService.login(loginRequest.getNickname(), loginRequest.getPassword());
        return tokenResponse(tokens);
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AccessTokenResponse>> refresh(
            @CookieValue(name = "refreshToken", required = false) String refreshToken
    ) {
        TokenPair tokens = authenticationService.refresh(refreshToken);
        return tokenResponse(tokens);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<?>> logout(
            @CookieValue(name = "refreshToken", required = false) String refreshToken
    ) {
        authenticationService.logout(refreshToken);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie("", Duration.ZERO))
                .body(ApiResponse.ok());
    }

    private ResponseEntity<ApiResponse<AccessTokenResponse>> tokenResponse(TokenPair tokens) {
        String cookie = refreshCookie(tokens.getRefreshToken(), jwtProperties.getRefreshExpiration());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie)
                .body(ApiResponse.ok(new AccessTokenResponse(tokens.getAccessToken())));
    }

    private String refreshCookie(String value, Duration maxAge) {
        return ResponseCookie.from("refreshToken", value)
                .httpOnly(true)
                .secure(jwtProperties.isCookieSecure())
                .sameSite("Strict")
                .path("/api/auth")
                .maxAge(maxAge)
                .build()
                .toString();
    }
}
