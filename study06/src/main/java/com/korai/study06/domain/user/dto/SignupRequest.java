package com.korai.study06.domain.user.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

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

}
