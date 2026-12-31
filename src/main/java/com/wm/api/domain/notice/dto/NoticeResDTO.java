package com.wm.api.domain.notice.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공지사항 응답 */
@Schema(description = "공지사항 응답")
@Getter
@Setter
@ToString
public class NoticeResDTO {

	/** 번호 */
	@Schema(description = "번호")
	private Long id;

	/** 제목 */
	@Schema(description = "제목")
	private String title;

	/** 내용 */
	@Schema(description = "내용 (HTML)")
	private String content;

	/** 게시일시 */
	@Schema(description = "게시일시")
	private LocalDateTime openDate;

	/** 읽지 않음 */
	@Schema(description = "읽지 않음 (가입한 뒤에 올라왔고 펼친 적 없는 공지)")
	private Boolean unread;

}
