package com.wm.api.common.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 체중 기록 테이블 */
@Getter
@Setter
@ToString
public class WeightEntity {

	/** 번호 */
	private Long id;

	/** 회원 번호 */
	private Long memberId;

	/** 체중 날짜 */
	private LocalDate weightDate;

	/** 체중 */
	private BigDecimal weight;

	/** 골격근량 */
	private BigDecimal muscle;

	/** 체지방률 */
	private BigDecimal fatRate;

	/** 생성일시 */
	private LocalDateTime createdDate;

	/** 수정일시 */
	private LocalDateTime modifiedDate;

}
