package com.wm.api.domain.login.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 로그인 토큰 재발급 요청 */
@Schema(description = "로그인 토큰 재발급 요청")
@Getter
@Setter
@ToString
public class LoginRefreshReqDTO {

	/** 재발급 토큰 */
	@Schema(description = "재발급 토큰")
	@NotBlank(message = "재발급 토큰은 필수입니다.")
	@ToString.Exclude
	private String refreshToken;

}
