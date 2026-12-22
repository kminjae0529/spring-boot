package com.korai.study05.domain.users.dto;

import com.korai.study05.domain.users.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserReq {
    private String username;
    private String password;
    private String name;
    private String email;

    public User toUser(){
        return new User(0, username, password, name, email);
    }


}
