package com.korai.study06.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    NICKNAME_DUPLICATE(HttpStatus.BAD_REQUEST, "닉네임 중복입니다"),
    USERNAME_DUPLICATE(HttpStatus.BAD_REQUEST, "이미존재하는 username입니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."),
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."),
    FIELD_VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "데이터 형식이 일치하지 않습니다.."),
    //INTERNAL_SERVER_ERROR : 500에러
    FIELD_MAIL_SEND(HttpStatus.INTERNAL_SERVER_ERROR, "메일 전송을 실패했습니다."),
    UNAUTHENTICATION(HttpStatus.UNAUTHORIZED, "잘못된 사용자 정보입니다."),
    INVALID_REFRESH(HttpStatus.UNAUTHORIZED, "유효하지 않은 리프레시 토큰입니다. 다시 로그인해 주세요."),
    REFRESH_REUSED(HttpStatus.UNAUTHORIZED, "토큰 재사용이 감지되었습니다. 다시 로그인해 주세요.");

    private final HttpStatus status;
    private final String message;
}