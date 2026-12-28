package com.korai.study05.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    USERNAME_DUPLICATE(HttpStatus.BAD_REQUEST, "이미 존재하는 username입니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."),
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."),
    FIELD_VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "데이터 형식이 일치하지 않습니다..");

    private final HttpStatus status;
    private final String message;
}