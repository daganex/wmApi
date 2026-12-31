package com.wm.api.domain.inquiry.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 문의 답변 읽음 처리 요청 */
@Schema(description = "문의 답변 읽음 처리 요청")
@Getter
@Setter
@ToString
public class InquiryReadReqDTO {

	/** 번호 */
	@Schema(description = "번호")
	@NotNull(message = "번호는 필수입니다.")
	private Long id;

}
