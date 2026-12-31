package com.wm.api.common.jwt;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.wm.api.common.entity.MemberEntity;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

/** 토큰 관리 */
@Component
public class JwtProvider {

	private static final String TOKEN_TYPE = "type";
	private static final String ACCESS     = "ACCESS";
	private static final String REFRESH    = "REFRESH";
	private static final String JOIN       = "JOIN";
	private static final String LOGIN_TYPE = "loginType";

	private final SecretKey secretKey;
	private final long accessTime;
	private final long refreshTime;
	private final long joinTime;

	public JwtProvider(
		@Value("${jwt.secret}") String secret, 
		@Value("${jwt.access-minutes}") long accessMinutes,
		@Value("${jwt.refresh-days}") long refreshDays, 
		@Value("${jwt.join-minutes}") long joinMinutes) {

		/* 서명 키 */
		secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));

		/* 밀리초 변환 */
		accessTime  = accessMinutes * 60 * 1000;
		refreshTime = refreshDays * 24 * 60 * 60 * 1000;
		joinTime    = joinMinutes * 60 * 1000;
	}

	/** 접속 토큰 발급 */
	public String createAccessToken(Long memberId) {
		return createToken(memberId, ACCESS, accessTime);
	}

	/** 재발급 토큰 발급 */
	public String createRefreshToken(Long memberId) {
		return createToken(memberId, REFRESH, refreshTime);
	}

	/** 가입 토큰 발급 */
	public String createJoinToken(String loginType, String socialId) {

		long now = System.currentTimeMillis();

		return Jwts.builder()
				.subject(socialId)						// 카카오, 구글 회원 번호
				.claim(TOKEN_TYPE, JOIN)				// 토큰 종류
				.claim(LOGIN_TYPE, loginType)			// 로그인 종류
				.issuedAt(new Date(now))				// 만든 시간
				.expiration(new Date(now + joinTime))	// 만료 시간
				.signWith(secretKey, Jwts.SIG.HS512)	// 서명
				.compact();
	}

	/** 접속 토큰의 회원 번호 조회 */
	public Long getAccessMemberId(String token) {
		return getMemberId(token, ACCESS);
	}

	/** 재발급 토큰의 회원 번호 조회 */
	public Long getRefreshMemberId(String token) {
		return getMemberId(token, REFRESH);
	}

	/** 가입 토큰의 카카오, 구글 회원 정보 조회 */
	public MemberEntity getJoinMember(String token) {

		try {

			Claims claims = Jwts.parser()
					.verifyWith(secretKey)		// 서명 확인
					.require(TOKEN_TYPE, JOIN)	// 토큰 종류 확인
					.build()
					.parseSignedClaims(token)	// 만료 시간 확인
					.getPayload();

			MemberEntity member = new MemberEntity();
			member.setSocialId(claims.getSubject());
			member.setLoginType(claims.get(LOGIN_TYPE, String.class));

			return member;

		} catch (JwtException | IllegalArgumentException e) {

			return null; // 비정상 토큰
		}
	}

	/** 토큰 발급 */
	private String createToken(Long memberId, String type, long time) {

		long now = System.currentTimeMillis();

		return Jwts.builder()
				.subject(String.valueOf(memberId))		// 회원 번호
				.claim(TOKEN_TYPE, type)				// 토큰 종류
				.issuedAt(new Date(now))				// 만든 시간
				.expiration(new Date(now + time))		// 만료 시간
				.signWith(secretKey, Jwts.SIG.HS512)	// 서명
				.compact();
	}

	/** 회원 번호 조회 */
	private Long getMemberId(String token, String type) {

		try {

			String memberId = Jwts.parser()
					.verifyWith(secretKey)		// 서명 확인
					.require(TOKEN_TYPE, type)	// 토큰 종류 확인
					.build()
					.parseSignedClaims(token)	// 만료 시간 확인
					.getPayload()
					.getSubject();

			return Long.valueOf(memberId);

		} catch (JwtException | IllegalArgumentException e) {
			
			return null; // 비정상 토큰
		}
	}

}
