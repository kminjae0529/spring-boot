package com.korai.study05.domain.users.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResp {
    //응답데이터에는 패스워드가 있으면 안됨
    private int userId;
    private String username;
    private String name;
    private String email;
}
