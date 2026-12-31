package com.wm.api.domain.inquiry.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 문의 응답 */
@Schema(description = "문의 응답")
@Getter
@Setter
@ToString
public class InquiryResDTO {

	/** 번호 */
	@Schema(description = "번호")
	private Long id;

	/** 문의 */
	@Schema(description = "문의")
	private String content;

	/** 답변 */
	@Schema(description = "답변 (답변 대기면 null)")
	private String answer;

	/** 문의일시 */
	@Schema(description = "문의일시")
	private LocalDateTime createdDate;

	/** 읽지 않음 */
	@Schema(description = "읽지 않음 (답변을 받았고 펼친 적 없는 문의)")
	private Boolean unread;

}
