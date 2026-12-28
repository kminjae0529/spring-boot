package com.korai.study06.domain.user.controller;

import com.korai.study06.domain.user.entity.User;
import com.korai.study06.domain.user.mapper.UserMapper;
import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserMapper userMapper;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<Map<String, Object>>> me(@AuthenticationPrincipal Integer userId) {
        User user = userMapper.findUserById(userId);
        if (user == null) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }

        List<String> roles = user.getUserRoles() == null
                ? List.of()
                : user.getUserRoles().stream()
                .filter(ur -> ur.getRole() != null)
                .map(ur -> ur.getRole().getName())
                .toList();

        Map<String, Object> profile = new LinkedHashMap<>();
        profile.put("userId", user.getUserId());
        profile.put("email", user.getEmail());
        profile.put("emailVerified", user.getEmailVerified());
        profile.put("nickname", user.getNickname());
        profile.put("status", user.getStatus());
        profile.put("roles", roles);

        return ResponseEntity.ok(ApiResponse.ok(profile));
    }
}
