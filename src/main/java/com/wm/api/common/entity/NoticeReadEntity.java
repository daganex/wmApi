package com.wm.api.common.entity;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공지사항 열람 테이블 */
@Getter
@Setter
@ToString
public class NoticeReadEntity {

	/** 번호 */
	private Long id;

	/** 회원 번호 */
	private Long memberId;

	/** 공지사항 번호 */
	private Long noticeId;

	/** 생성일시 */
	private LocalDateTime createdDate;

}
