package com.wm.api.domain.inquiry.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 문의 수정 요청 */
@Schema(description = "문의 수정 요청")
@Getter
@Setter
@ToString
public class InquiryUpdateReqDTO {

	/** 번호 */
	@Schema(description = "번호")
	@NotNull(message = "번호는 필수입니다.")
	private Long id;

	/** 문의 */
	@Schema(description = "문의 (500자까지)")
	@NotBlank(message = "문의는 필수입니다.")
	@Size(max = 500, message = "문의는 500자까지만 가능합니다.")
	private String content;

}
