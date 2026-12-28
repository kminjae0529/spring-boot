package com.korai.study06.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
//최종객체임
public class TokenPair {
    private String accessToken;
    private String refreshToken;
}
