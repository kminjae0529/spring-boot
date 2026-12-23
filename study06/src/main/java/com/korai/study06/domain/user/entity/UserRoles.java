package com.korai.study06.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRoles {
    private int userId;
    private int roleId;
    private LocalDateTime grantedAt;
}
