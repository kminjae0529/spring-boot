package com.korai.study06.domain.user.service;

import com.korai.study06.domain.mail.service.MailService;
import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.domain.user.dto.TokenPair;
import com.korai.study06.domain.user.entity.RefreshToken;
import com.korai.study06.domain.user.entity.User;
import com.korai.study06.domain.user.entity.UserCredentials;
import com.korai.study06.domain.user.entity.UserRoles;
import com.korai.study06.domain.user.mapper.RefreshTokenMapper;
import com.korai.study06.domain.user.mapper.UserCredentialsMapper;
import com.korai.study06.domain.user.mapper.UserMapper;
import com.korai.study06.domain.user.mapper.UserRolesMapper;
import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.util.jwt.JwtProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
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
    private final MailService mailService;
    //어떤 기능, 어떤 서비스를 제공하냐

    public void emailVerified(String token) {
        //Clams는 담고 싶은 자료로 key, value로 형성되어있음
        //subject
        try {
            Claims claims = jwtProvider.parse(token, "email_verified");
            int userId = Integer.parseInt(claims.getSubject());
            userMapper.updateEmailVerified(userId);
        } catch (JwtException e) {
            throw new BusinessException(ErrorCode.JWT_ERROR);
        }

    }

    //회원가입
    // 트랜잭샨 : 작업 단위, 메서드에서 하나라도 터지면 롤백해라
    @Transactional(rollbackFor = Exception.class)
    public void signup(SignupRequest signupRequest) {
        User foundUser = userMapper.findUserByNickname(signupRequest.getNickname());
        if (foundUser != null) {
            throw new BusinessException(ErrorCode.NICKNAME_DUPLICATE);
        }

        //이메일 인증이 되지 않았다면 회원가입이 안되도록 하기

        //유저 매퍼를 통해 인서틀르 해줘야 해
        User newUser = signupRequest.toUser();  //제네레이트 키 값 때문에 변수에 지정해서 써야 함
        userMapper.insert(newUser);
        UserCredentials userCredentials = signupRequest.toUserCredentials(newUser.getUserId(), passwordEncoder);
        userCredentialsMapper.insert(userCredentials);

        UserRoles userRoles = UserRoles.builder()
                .userId(newUser.getUserId())
                .roleId(2)
                .build();
        userRolesMapper.insert(userRoles);

        mailService.sendSignupEmailVerified(newUser.getEmail(), newUser.getUserId());
    }

    @Transactional(rollbackFor = Exception.class)
    public TokenPair login(String nickname, String password) {
        User foundUser = userMapper.findUserByNickname(nickname);
        if (foundUser == null) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);
        }
        //로그인 시도한 비밀번호 = 1q2w3e4r!, 데이터베이스에 저장된 비밀번호는 암호화된 정보임
        //DB에 암호화된 정보와, 사용자가 입력한 password가 똑같은지 확인 하는 메서드임
        if (!passwordEncoder.matches(password, foundUser.getUserCredentials().getPasswordHash())) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);
        }
        //이메일 인증 구현
        if (!foundUser.isEmailVerified()) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATED_EMAIL);
        }
        return issueTokens(foundUser);
    }

    private TokenPair issueTokens(User user) {
        String accessToken = jwtProvider.createAccessToken(user.getUserId(), user.getUserRoles().getFirst().getRole().getName());
        String refreshToken = jwtProvider.createRefreshToken(user.getUserId());

        RefreshToken newRefreshToken = RefreshToken.builder()
                .userId(user.getUserId())
                .tokenHash(sha256(refreshToken))
                .expiresAt(LocalDateTime.now()
                .plus(jwtProvider.getJwtProperties().getRefreshExpiration()))
                .build();

        refreshTokenMapper.insert(newRefreshToken);

        return new TokenPair(accessToken, refreshToken);
    }

    private String sha256(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
