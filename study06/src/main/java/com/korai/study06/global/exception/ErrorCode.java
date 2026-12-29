package com.korai.study06.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    NICKNAME_DUPLICATE(HttpStatus.BAD_REQUEST, "이미 존재하는 닉네임입니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."),
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."),
    FIELD_VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "데이터 형식이 일치하지 않습니다."),
    //INTERNAL_SERVER_ERROR : 500에러
    FIELD_MAIL_SEND(HttpStatus.INTERNAL_SERVER_ERROR, "메일 전송 실패."),
    UNAUTHENTICATED(HttpStatus.UNAUTHORIZED, "잘못된 사용자 정보입니다."),
    UNAUTHENTICATED_EMAIL(HttpStatus.UNAUTHORIZED, "이메일 인증이 완료되지 않았습니다."),
    JWT_ERROR(HttpStatus.BAD_REQUEST, "유효하지 않는 토큰입니다.");

    private final HttpStatus status;
    private final String message;
}
