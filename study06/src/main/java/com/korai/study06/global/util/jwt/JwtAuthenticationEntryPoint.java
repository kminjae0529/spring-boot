package com.korai.study06.global.util.jwt;

import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.response.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        System.out.println("시큐리티 예외터지면 이쪽으로 옴");
        System.out.println(request.getRequestURL());
        ErrorCode errorCode = ErrorCode.UNAUTHENTICATED;    //오류코드가 무조건 401임 , jwt에러로 들어오면, jwt에 대한 에러코드를 응답 줄거임

        if (request.getAttribute("jwtError") != null) {
            errorCode = (ErrorCode) request.getAttribute("jwtError");
        }

        response.setStatus(errorCode.getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8);

        response.getWriter().println(objectMapper.writeValueAsString(ApiResponse.fail(errorCode)));
    }
}
