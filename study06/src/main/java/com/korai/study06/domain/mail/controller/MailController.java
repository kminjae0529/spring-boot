package com.korai.study06.domain.mail.controller;

import com.korai.study06.domain.mail.service.MailService;
import com.korai.study06.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mails")
@RequiredArgsConstructor
public class MailController {
    private final MailService mailService;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> send() {
        mailService.sendText();
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
