package com.wm.api.common.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 회원 테이블 */
@Getter
@Setter
@ToString
public class MemberEntity {

	/** 번호 */
	private Long id;

	/** 닉네임 */
	private String nickname;

	/** 카카오, 구글 회원 번호 */
	private String socialId;

	/** 로그인 종류 */
	private String loginType;

	/** 마지막 이용일 */
	private LocalDate lastDate;

	/** 휴식 타이머 초 */
	private Integer restSec;

	/** 캘린더 헬스 색 */
	private String gymColor;

	/** 캘린더 러닝 색 */
	private String runColor;

	/** 캘린더 체중 색 */
	private String weightColor;

	/** 이용 정지 */
	private Boolean disabled;

	/** 생성일시 */
	private LocalDateTime createdDate;

	/** 수정일시 */
	private LocalDateTime modifiedDate;

}
