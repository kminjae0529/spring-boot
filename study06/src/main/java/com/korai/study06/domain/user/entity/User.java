package com.korai.study06.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // 스태틱으로 빌더라는 녀석을 사용할수있음
public class User {
    //이거 기준으로 데이터베이스 테이블 만들었음
    private int userId;
    private String email;
    private boolean emailVerified;
    private String nickname;
    private String status;  //ACTIVE는 정상, SUSPENDED는 정지, WITHDRAWN는 탈퇴
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    //user테이블에 외래키로 설정되어있음
    private UserCredentials userCredentials;
    private List<UserRoles> userRoles;  //여러개를 담는 규칙이니 리스트
}
//중복검사, 응답으로 벨리데이션 응답,