package com.korai.study06.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCredentials {

    private int userId;
    private String passwordHash;
    private LocalDateTime passwordChangedAt;

}
