package com.wm.api.common.entity;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 운동 종목 테이블 */
@Getter
@Setter
@ToString
public class ExerciseEntity {

	/** 번호 */
	private Long id;

	/** 종목 이름 */
	private String name;

	/** 부위 */
	private String part;

	/** 기구 */
	private String equipment;

	/** 자극 부위 */
	private String target;

	/** 다른 이름 */
	private String alias;

	/** 운동 GIF 주소 */
	private String imageUrl;

	/** 운동 방법 */
	private String guide;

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
