package com.wm.api.domain.faq.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 자주 묻는 질문 응답 */
@Schema(description = "자주 묻는 질문 응답")
@Getter
@Setter
@ToString
public class FaqResDTO {

	/** 번호 */
	@Schema(description = "번호")
	private Long id;

	/** 질문 */
	@Schema(description = "질문")
	private String question;

	/** 답변 */
	@Schema(description = "답변 (HTML)")
	private String answer;

}
