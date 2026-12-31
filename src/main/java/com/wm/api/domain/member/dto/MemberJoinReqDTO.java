package com.wm.api.domain.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 회원가입 요청 */
@Schema(description = "회원가입 요청")
@Getter
@Setter
@ToString
public class MemberJoinReqDTO {

	/** 가입 토큰 */
	@Schema(description = "가입 토큰 (로그인 결과가 JOIN일 때 받은 값)")
	@NotBlank(message = "가입 토큰은 필수입니다.")
	@ToString.Exclude
	private String joinToken;

	/** 닉네임 */
	@Schema(description = "닉네임 (2~10자, 한글, 영문, 숫자)", example = "입짱")
	@NotBlank(message = "닉네임은 필수입니다.")
	@Pattern(regexp = "^[가-힣ㄱ-ㅎㅏ-ㅣa-zA-Z0-9]{2,10}$", message = "닉네임은 2~10자의 한글, 영문, 숫자만 가능합니다.")
	private String nickname;

}
