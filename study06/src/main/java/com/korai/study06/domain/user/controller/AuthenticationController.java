package com.korai.study06.domain.user.controller;

import com.korai.study06.domain.user.dto.LoginRequest;
import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.domain.user.dto.TokenPair;
import com.korai.study06.domain.user.service.AuthenticationService;
import com.korai.study06.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<?>> signup(@Valid @RequestBody SignupRequest signupRequest) {
        System.out.println(signupRequest);
        authenticationService.signup(signupRequest);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<TokenPair>> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(ApiResponse.ok(authenticationService.login(loginRequest.getNickname(), loginRequest.getPassword())));
    }

    @GetMapping("/email")
    public ResponseEntity<ApiResponse<?>> emailVerified(@RequestParam String token){
        authenticationService.emailVerified(token);
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
