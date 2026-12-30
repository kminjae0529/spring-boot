package com.korai.study06.global.util.jwt;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthenticationFilter extends OncePerRequestFilter {
    //모든 요청이 들어오 ㄹ때 시큐리티 필터에 거치고 컨트롤러로 가야 함
    //Authentication:인증, 필터에서도 요청, 응답해줄수있음, JWT토큰 인증이 안되면 컨트롤러에 못들어감
    //스프링부트 시큐리티 내부에 필토ㅓ가 없어서 우리가 직접 만들어야 함
    //토큰인증은 요청을 날릴 때 서버가 살아있는지 확인하는게 있음, 그 이후에 내가 요청을 날릴 때 인증정보, 추가정보를 보내도 되는 지 정찰하는거임
    //그 요청을 옵션's 요청이라고 함.
    //OncePerRequestFilter : 정찰병 + 요청을 한 번에 처리함, 그냥 필터 인터페이스를 사용하면, 정찰병(1회) + 요청(1회) = 총 2회
    //저 위에 필터를 사용하면 불필요하게 로직 2번을 작동하게하는게 아니라, 정찰병 + 요청 포함 1번에 로직을 작동시키기위해 스프링부트에서 만듬

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("필터동작");
        System.out.println(request.getRequestURL());
        filterChain.doFilter(request, response);    //다음 필터를 호출하는거임, 즉 필터를 넘어가게 하는거임
    }
}
