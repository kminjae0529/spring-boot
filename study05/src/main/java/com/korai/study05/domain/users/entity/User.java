package com.korai.study05.domain.users.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    //테이블 만들면 엔티티 만들어야 함 
    private int userId;
    private String username;
    private String password;
    private String name;
    private String email;
}
