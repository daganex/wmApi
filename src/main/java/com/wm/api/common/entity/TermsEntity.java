package com.wm.api.common.entity;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 약관 테이블 */
@Getter
@Setter
@ToString
public class TermsEntity {

	/** 번호 */
	private Long id;

	/** 약관 종류 */
	private String termsType;

	/** 본문 */
	private String content;

	/** 생성일시 */
	private LocalDateTime createdDate;

	/** 생성한 관리자 */
	private Long createdId;

}
