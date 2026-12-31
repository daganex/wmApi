package com.wm.api.domain.login.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 로그인 응답 */
@Schema(description = "로그인 응답")
@Getter
@Setter
@ToString
public class LoginResDTO {

	/** 로그인 결과 */
	@Schema(description = "로그인 결과 (LOGIN: 로그인 완료, JOIN: 회원가입 필요, STOP: 이용 정지(1:1 문의만 가능))")
	private String result;

	/** 접속 토큰 */
	@Schema(description = "접속 토큰 (LOGIN, STOP일 때)")
	@ToString.Exclude
	private String accessToken;

	/** 재발급 토큰 */
	@Schema(description = "재발급 토큰 (LOGIN, STOP일 때)")
	@ToString.Exclude
	private String refreshToken;

	/** 가입 토큰 */
	@Schema(description = "가입 토큰 (JOIN일 때)")
	@ToString.Exclude
	private String joinToken;

}
