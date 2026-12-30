package com.korai.study06.global.util.jwt;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@Getter
@ConfigurationProperties(prefix = "jwt")
@RequiredArgsConstructor

public class JwtProperties {
    private final String secret;
    private final Duration accessExpiration; // "15m" → Duration 자동 변환
    private final Duration refreshExpiration;
    private final Duration emailVerifiedExpiration;
    private final boolean cookieSecure;
}
