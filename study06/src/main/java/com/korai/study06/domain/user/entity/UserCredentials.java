package com.korai.study06.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCredentials {

    private int userId;
    private String passwordHash;
    private LocalDateTime passwordChangeedAt;
}
