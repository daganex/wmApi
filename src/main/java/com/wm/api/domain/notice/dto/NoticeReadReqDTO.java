package com.wm.api.domain.notice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공지사항 읽음 처리 요청 */
@Schema(description = "공지사항 읽음 처리 요청")
@Getter
@Setter
@ToString
public class NoticeReadReqDTO {

	/** 공지사항 번호 */
	@Schema(description = "공지사항 번호")
	@NotNull(message = "공지사항 번호는 필수입니다.")
	private Long noticeId;

}
