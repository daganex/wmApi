package com.wm.api.common.jwt;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.wm.api.common.entity.MemberEntity;
import com.wm.api.domain.member.mapper.MemberMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

/** 인증: 토큰 확인 필터 */
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	/** 정지되지 않은 회원의 권한 */
	public static final String MEMBER = "MEMBER";

	private static final String BEARER = "Bearer ";

	private final JwtProvider jwtProvider;
	private final MemberMapper memberMapper;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

		/* 요청 헤더 조회 */
		String header = request.getHeader(HttpHeaders.AUTHORIZATION);

		if (header != null && header.startsWith(BEARER)) {

			/* 토큰 회원 번호 조회 */
			Long memberId = jwtProvider.getAccessMemberId(header.substring(BEARER.length()));

			if (memberId != null) {

				/* 회원 조회 */
				MemberEntity searchEntity = new MemberEntity();
				searchEntity.setId(memberId);

				MemberEntity member = memberMapper.selectMemberById(searchEntity);

				/* 로그인 회원 설정(탈퇴한 회원은 제외) */
				if (member != null) {

					List<GrantedAuthority> authorities = new ArrayList<>();

					if (!member.getDisabled()) {
						authorities.add(new SimpleGrantedAuthority(MEMBER));
					}

					SecurityContext context = SecurityContextHolder.createEmptyContext();
					context.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(memberId, null, authorities));
					SecurityContextHolder.setContext(context);
				}
			}
		}

		/* 다음 단계로 넘기기 */
		filterChain.doFilter(request, response);
	}

}
