package com.wm.api.common.entity;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공지사항 테이블 */
@Getter
@Setter
@ToString
public class NoticeEntity {

	/** 번호 */
	private Long id;

	/** 제목 */
	private String title;

	/** 내용 */
	private String content;

	/** 게시일시 */
	private LocalDateTime openDate;

	/** 숨김 */
	private Boolean disabled;

	/** 삭제 여부 */
	private Boolean deleted;

	/** 생성일시 */
	private LocalDateTime createdDate;

	/** 생성한 관리자 */
	private Long createdId;

	/** 수정일시 */
	private LocalDateTime modifiedDate;

	/** 수정한 관리자 */
	private Long modifiedId;

}
