package com.korai.study06.global.config;

import com.korai.study06.global.util.jwt.JwtAuthenticationEntryPoint;
import com.korai.study06.global.util.jwt.JwtAuthenticationFilter;
import com.korai.study06.global.util.jwt.JwtProperties;
import com.korai.study06.global.util.jwt.JwtProvider;
import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.time.Duration;
import java.util.List;

@Configuration          // 빈을 관리하는 어노테이션
@EnableWebSecurity
@EnableConfigurationProperties(JwtProperties.class)
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Value("${app.cors.allowed-origins}")
    private List<String> allowedOrigins;

    //시큐리티 라이브러리에 어떤 페이지는 인증, 어떤페이지는 인증 없이 들어갈 수 있음
    //그에 대한 세팅하는 부분임, 시큐리티 필터의 설정들을 세터로 설정중임
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtProperties jwtProperties, JwtProvider jwtProvider) {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable) //얘때매 폼로그인 없어진거임
                .httpBasic(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                                .requestMatchers("/api/auth/**", "/api/mails/**").permitAll()
                                .requestMatchers("/swagger-ui.html").permitAll()
                                .requestMatchers("/swagger-ui/**").permitAll()
                                .requestMatchers("/v3/api-docs/**").permitAll()
                                .requestMatchers("/v3/api-docs.yaml").permitAll()
                                .requestMatchers("/.well-known/**").permitAll()
                                .requestMatchers("/error/**").permitAll()
                                .anyRequest().authenticated()
                        //이제로그인하면 토큰을 발행해서 오기때문에, 닉네임, 패스워드로 로그인하는 로직이 아니기때문에 우리 로직이, 그래서
                        //닉네임, 패스워드 전에 필터를 걸어서, 통과시켜야 함, 지금 밑에는 세션 로그인 방식임 REST API 쓴다고 하면 밑에 로직
                ).addFilterBefore(new JwtAuthenticationFilter(jwtProvider), UsernamePasswordAuthenticationFilter.class)
                //토큰 검사를 하려면 필터 안에서 JwtProvider가 필요합니다. 토큰을 파싱하고 검증하는 일을 거기서 하기 때문
                .exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint)); //authenticated() : 인증을 거쳐야 하는거임
        return http.build();
    }

    //reactive 없는걸로 하기 !
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // 허용할 출처 (프론트엔드 주소)
        config.setAllowedOrigins(allowedOrigins);
        // 허용할 HTTP 메서드
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        // 허용할 헤더
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        // 쿠키/인증 정보(Authorization 등) 포함 허용
        config.setAllowCredentials(true);
        config.setMaxAge(Duration.ofHours(1));

        UrlBasedCorsConfigurationSource urlBasedCorsConfigurationSource = new UrlBasedCorsConfigurationSource();
        urlBasedCorsConfigurationSource.registerCorsConfiguration("/**", config);
        return urlBasedCorsConfigurationSource;
    }

    //BCryptPasswordEncoder 이거가 스웨거 들어갔을 때 사용자, 비밇번호 적는게 생김
    @Bean   //IOC컨테이너에서 생성된 객체(인스턴스)
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
