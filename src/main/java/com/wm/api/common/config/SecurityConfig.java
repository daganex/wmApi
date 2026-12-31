package com.wm.api.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.wm.api.common.jwt.JwtAccessDeniedHandler;
import com.wm.api.common.jwt.JwtAuthenticationEntryPoint;
import com.wm.api.common.jwt.JwtAuthenticationFilter;
import com.wm.api.common.jwt.JwtProvider;
import com.wm.api.domain.member.mapper.MemberMapper;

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

	/** 정지된 회원도 쓰는 주소 */
	private static final String STOPPED_URL = "/v1/inquiry/**";

	private final JwtProvider jwtProvider;
	private final MemberMapper memberMapper;
	private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
	private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable());                                                                                        // CSRF 방어 끄기
		http.logout(logout -> logout.disable());                                                                                  // 로그아웃 끄기
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));                        // 세션 끄기
		http.addFilterBefore(new JwtAuthenticationFilter(jwtProvider, memberMapper), UsernamePasswordAuthenticationFilter.class); // 인증: 토큰 확인
		http.authorizeHttpRequests(auth -> auth.requestMatchers(PUBLIC_URLS).permitAll());                                        // 인가: 로그인 없이 허용
		http.authorizeHttpRequests(auth -> auth.requestMatchers(STOPPED_URL).authenticated());                                    // 인가: 정지된 회원도 허용
		http.authorizeHttpRequests(auth -> auth.anyRequest().hasAuthority(JwtAuthenticationFilter.MEMBER));                       // 인가: 정지되지 않은 회원만 허용
		http.exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint));                     // 실패 응답: 401
		http.exceptionHandling(exception -> exception.accessDeniedHandler(jwtAccessDeniedHandler));                               // 실패 응답: 403
		return http.build();
	}

}
