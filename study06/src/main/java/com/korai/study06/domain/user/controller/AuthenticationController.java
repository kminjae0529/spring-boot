package com.korai.study06.domain.user.controller;

import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.global.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthenticationController {

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<?>> signup(@Valid @RequestBody SignupRequest signupRequest) {
        System.out.println(signupRequest);
        return ResponseEntity.ok(ApiResponse.ok());
    }

}
