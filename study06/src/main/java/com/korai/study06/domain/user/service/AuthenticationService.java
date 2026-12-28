package com.korai.study06.domain.user.service;

import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.domain.user.dto.TokenPair;
import com.korai.study06.domain.user.entity.RefreshTokens;
import com.korai.study06.domain.user.entity.User;
import com.korai.study06.domain.user.entity.UserCredentials;
import com.korai.study06.domain.user.entity.UserRoles;
import com.korai.study06.domain.user.mapper.RefreshTokenMapper;
import com.korai.study06.domain.user.mapper.UserCredentialsMapper;
import com.korai.study06.domain.user.mapper.UserMapper;
import com.korai.study06.domain.user.mapper.UserRolesMapper;
import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.utill.jwt.JwtProperties;
import com.korai.study06.global.utill.jwt.JwtProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserMapper userMapper;
    private final UserCredentialsMapper userCredentialsMapper;
    private final UserRolesMapper userRolesMapper;
    private final RefreshTokenMapper refreshTokenMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final JwtProperties jwtProperties;

    //회원가입
    // 트랜잭션 : 작업 단위, 메서드에서 하나라도 터지면 롤백해라
    @Transactional(rollbackFor = Exception.class)
    public void signup(SignupRequest signupRequest) {
        User foundUser = userMapper.findUserByNickname(signupRequest.getNickname());
        if (foundUser != null) {
            throw new BusinessException(ErrorCode.NICKNAME_DUPLICATE);
        }
        //유저 매퍼를 통해 인서트를 해줘야 해
        User newUser = signupRequest.toUser();  //제네레이트 키 값 때문에 변수에 지정해서 써야 함
        userMapper.insert(newUser);
        UserCredentials userCredentials = signupRequest.toUserCredentials(newUser.getUserId(), passwordEncoder);
        userCredentialsMapper.insert(userCredentials);

        UserRoles userRoles = UserRoles.builder().userId(newUser.getUserId()).roleId(2).build();
        userRolesMapper.insert(userRoles);
    }

    @Transactional(rollbackFor = Exception.class)
    public TokenPair login(String nickname, String password) {
        User foundUser = userMapper.findUserByNickname(nickname);
        if (foundUser == null || foundUser.getUserCredentials() == null) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATION);
        }
        //로그인 시도한 비밀번호와 DB의 BCrypt 해시가 일치하지 않으면 예외 발생
        if (!passwordEncoder.matches(password, foundUser.getUserCredentials().getPasswordHash())) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATION);
        }

        return issueTokens(foundUser);
    }

    // 예외를 던져도 "전체 폐기" UPDATE는 커밋되어야 하므로 noRollbackFor가 필요하다
    @Transactional(noRollbackFor = BusinessException.class)
    public TokenPair refresh(String refreshToken) {
        int userId = verifyRefreshToken(refreshToken);
        if (refreshTokenMapper.revoke(sha256(refreshToken)) == 0) {
            refreshTokenMapper.revokeAllByUserId(userId);
            throw new BusinessException(ErrorCode.REFRESH_REUSED);
        }

        User foundUser = userMapper.findUserById(userId);
        if (foundUser == null) {
            throw new BusinessException(ErrorCode.INVALID_REFRESH);
        }

        return issueTokens(foundUser);
    }

    @Transactional(rollbackFor = Exception.class)
    public void logout(String refreshToken) {
        if (refreshToken != null && !refreshToken.isBlank()) {
            refreshTokenMapper.revoke(sha256(refreshToken));
        }
    }

    private TokenPair issueTokens(User user) {
        String roleName = extractRoleName(user);
        String accessToken = jwtProvider.createAccessToken(user.getUserId(), roleName);
        String refreshToken = jwtProvider.createRefreshToken(user.getUserId());

        RefreshTokens entity = RefreshTokens.builder()
                .userId(user.getUserId())
                .tokenHash(sha256(refreshToken))
                .expiresAt(LocalDateTime.now().plus(jwtProperties.getRefreshExpiration()))
                .build();
        refreshTokenMapper.insert(entity);

        return new TokenPair(accessToken, refreshToken);
    }

    private String extractRoleName(User user) {
        if (user.getUserRoles() == null || user.getUserRoles().isEmpty()
                || user.getUserRoles().getFirst().getRole() == null) {
            return "USER";
        }
        return user.getUserRoles().getFirst().getRole().getName();
    }

    private int verifyRefreshToken(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new BusinessException(ErrorCode.INVALID_REFRESH);
        }
        try {
            Claims claims = jwtProvider.parse(refreshToken, "refresh");
            return Integer.parseInt(claims.getSubject());
        } catch (JwtException | IllegalArgumentException e) {
            throw new BusinessException(ErrorCode.INVALID_REFRESH);
        }
    }

    private String sha256(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(value
                    .getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
