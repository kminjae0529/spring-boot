package com.korai.study06.global.util.jwt;


import com.korai.study06.global.exception.ErrorCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.security.Security;
import java.util.List;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    //모든 요청이 들어오 ㄹ때 시큐리티 필터에 거치고 컨트롤러로 가야 함
    //Authentication:인증, 필터에서도 요청, 응답해줄수있음, JWT토큰 인증이 안되면 컨트롤러에 못들어감
    //스프링부트 시큐리티 내부에 필토ㅓ가 없어서 우리가 직접 만들어야 함
    //토큰인증은 요청을 날릴 때 서버가 살아있는지 확인하는게 있음, 그 이후에 내가 요청을 날릴 때 인증정보, 추가정보를 보내도 되는 지 정찰하는거임
    //그 요청을 옵션's 요청이라고 함.
    //OncePerRequestFilter : 정찰병 + 요청을 한 번에 처리함, 그냥 필터 인터페이스를 사용하면, 정찰병(1회) + 요청(1회) = 총 2회
    //저 위에 필터를 사용하면 불필요하게 로직 2번을 작동하게하는게 아니라, 정찰병 + 요청 포함 1번에 로직을 작동시키기위해 스프링부트에서 만듬
    private final JwtProvider jwtProvider;
    private static final String PREFIX = "Bearer ";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        System.out.println(request.getRequestURL());
//        String authorization = request.getHeader("Authorization") 똑같은 코드임
        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authorization != null && authorization.startsWith(PREFIX)) {
            //Bearer로 시작하면 앞으로 jwt토큰 앞에는 Bearer가 붙음, 즉 access토큰임
            //여기서 false가 뜨면, 403에러, authorization은 헤더에 있음
            String accessToken = authorization.substring(PREFIX.length());
            try {
                Claims claims = jwtProvider.parse("", "access");    //parse쓰면, Cliams 사용 가능함
                //토큰을 만들때 정보를넣어둠, 걔내들이 claim임, Claims은 그 정보를 묶은거임, 토큰을 받아서 풀어 헤치면 claim으로 바뀜
                //payload꺼내면 안에 있는것들 claim들이다
                int userId = Integer.parseInt(claims.getSubject());
                List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(claims.get("role").toString()));

                //여기 밑에 3줄은 고정임
                SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
                securityContext.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(userId, null, authorities));
                SecurityContextHolder.setContext(securityContext);
            } catch (JwtException e) {
                request.setAttribute("jwt에러", ErrorCode.JWT_ERROR);
            }

        }

        filterChain.doFilter(request, response);    //다음 필터를 호출하는거임, 즉 필터를 넘어가게 하는거임
    }
}
