package com.korai.study06.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    //이거 기준으로 데이터베이스 테이블 만들었음
    private int userId;
    private String email;
    private String emailVerified;
    private String nickname;
    private String status;  //ACTIVE는 정상, SUSPENDED는 정지, WITHDRAWN는 탈퇴
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
