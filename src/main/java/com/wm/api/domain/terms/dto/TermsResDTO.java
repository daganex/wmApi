package com.wm.api.domain.terms.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 약관 응답 */
@Schema(description = "약관 응답")
@Getter
@Setter
@ToString
public class TermsResDTO {

	/** 본문 */
	@Schema(description = "본문 (HTML)")
	private String content;

	/** 시행일 */
	@Schema(description = "시행일")
	private LocalDateTime createdDate;

}
