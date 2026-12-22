package com.korai.study05.domain.users.dto;

import com.korai.study05.domain.users.entity.User;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserReq {
//    @Pattern()
    private String username;
    private String password;
    private String name;
    private String email;

    //프론트로부터 받은 객체를 user로 변환하는 행위임

    public User toUser(){
        return new User(0, username, password, name, email);
    }

}
