package com.wm.api.common.entity;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 1:1 문의 테이블 */
@Getter
@Setter
@ToString
public class InquiryEntity {

	/** 번호 */
	private Long id;

	/** 회원 번호 */
	private Long memberId;

	/** 문의 */
	private String content;

	/** 답변 */
	private String answer;

	/** 답변일시 */
	private LocalDateTime answerDate;

	/** 답변한 관리자 */
	private Long answerId;

	/** 답변 읽음 */
	private Boolean answerRead;

	/** 삭제 여부 */
	private Boolean deleted;

	/** 생성일시 */
	private LocalDateTime createdDate;

	/** 수정일시 */
	private LocalDateTime modifiedDate;

}
