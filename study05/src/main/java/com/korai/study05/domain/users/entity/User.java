package com.korai.study05.domain.users.entity;

import com.korai.study05.domain.users.dto.UserResp;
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

    //변환이 필요함 : 유저 리스폰스로 변환하는 작업임
    //DB에 값을 전달할 때 바로 전달하는게 아니라, 바꿔줘야 함
    public UserResp toUserResp(){
        return new UserResp(userId, username, name, email);
    }

}
