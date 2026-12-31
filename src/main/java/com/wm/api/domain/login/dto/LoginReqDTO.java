package com.wm.api.domain.login.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 로그인 요청 */
@Schema(description = "로그인 요청")
@Getter
@Setter
@ToString
public class LoginReqDTO {

	/** 로그인 종류 */
	@Schema(description = "로그인 종류 (KAKAO: 카카오, GOOGLE: 구글)", example = "KAKAO")
	@NotBlank(message = "로그인 종류는 필수입니다.")
	private String loginType;

	/** 인가 코드 */
	@Schema(description = "인가 코드 (카카오, 구글 로그인 후 주소에 붙는 code 값)")
	@NotBlank(message = "인가 코드는 필수입니다.")
	@ToString.Exclude
	private String code;

}
