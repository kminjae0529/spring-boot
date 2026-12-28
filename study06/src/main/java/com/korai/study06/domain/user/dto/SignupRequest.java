package com.korai.study06.domain.user.dto;

import com.korai.study06.domain.user.entity.User;
import com.korai.study06.domain.user.entity.UserCredentials;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;

@Data
public class SignupRequest {

    @NotNull(message = "이메일을 입력해 주세요.")
    @Pattern(
            regexp = "^(?=.{1,254}$)[A-Za-z0-9._%+-]+@(?:[A-Za-z0-9-]+\\.)+[A-Za-z]{2,}$",
            message = "올바른 이메일 형식이 아닙니다.")
    private String email;

    @NotNull(message = "비밀번호를 입력해 주세요.")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+=-])[A-Za-z\\d!@#$%^&*()_+=-]{8,20}$",
            message = "비밀번호는 영문, 숫자, 특수문자를 모두 포함해 8~20자로 입력해 주세요.")
    private String password;

    @NotNull(message = "닉네임을 입력해 주세요.")
    @Pattern(
            regexp = "^[가-힣A-Za-z0-9]{2,10}$",
            message = "닉네임은 한글, 영문, 숫자만 사용해 2~10자로 입력해 주세요.")
    private String nickname;

    //빌더 :
    public User toUser(){

        return User.builder()
                .email(email)
                .nickname(nickname)
                .build();   //여기 이부분에서 new user가 됨
    }

    public UserCredentials toUserCredentials(int userId, PasswordEncoder passwordEncoder){
        return UserCredentials.builder()
                .userId(userId)
                .passwordHash(passwordEncoder.encode(password)) //해쉬화 된 암호여야 해 , 즉 암호화 된 비밀번호
                //우리가 택스트 입력한 걸 암호화 해줌
                //자동객체 주입 : 같은 IOC안에 들어있는 얘들만 가능함
                .build();
    }

}
