package com.wm.api.domain.notice.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공지사항, 열람 조회 결과 */
@Getter
@Setter
@ToString
public class NoticeDTO {

	/** 번호 */
	private Long id;

	/** 제목 */
	private String title;

	/** 내용 */
	private String content;

	/** 게시일시 */
	private LocalDateTime openDate;

	/** 열람 번호 */
	private Long noticeReadId;

}
