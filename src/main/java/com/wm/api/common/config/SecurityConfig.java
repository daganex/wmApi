package com.wm.api.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.wm.api.common.jwt.JwtAuthenticationEntryPoint;
import com.wm.api.common.jwt.JwtAuthenticationFilter;
import com.wm.api.common.jwt.JwtProvider;

import lombok.RequiredArgsConstructor;

/** 로그인 확인 설정 */
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

	/** 로그인 없이 쓰는 주소 */
	private static final String[] PUBLIC_URLS = {
			"/health",
			"/error",
			"/swagger-ui.html",
			"/swagger-ui/**",
			"/v3/api-docs/**",
			"/v1/login",
			"/v1/login/refresh",
			"/v1/member/join",
			"/v1/terms/detail"
	};

	private final JwtProvider jwtProvider;
	private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable());                                                                              // CSRF 방어 끄기
		http.logout(logout -> logout.disable());                                                                        // 로그아웃 끄기
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));              // 세션 끄기
		http.addFilterBefore(new JwtAuthenticationFilter(jwtProvider), UsernamePasswordAuthenticationFilter.class);     // 인증: 토큰 확인
		http.authorizeHttpRequests(auth -> auth.requestMatchers(PUBLIC_URLS).permitAll().anyRequest().authenticated()); // 인가: 주소별 로그인 확인
		http.exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint));           // 실패 응답: 401
		return http.build();
	}

}
