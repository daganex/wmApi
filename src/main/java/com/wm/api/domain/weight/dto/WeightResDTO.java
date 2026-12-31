package com.wm.api.domain.weight.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 체중 응답 */
@Schema(description = "체중 응답")
@Getter
@Setter
@ToString
public class WeightResDTO {

	/** 번호 */
	@Schema(description = "번호")
	private Long id;

	/** 체중 날짜 */
	@Schema(description = "체중 날짜")
	private LocalDate weightDate;

	/** 체중 */
	@Schema(description = "체중 (kg)")
	private BigDecimal weight;

	/** 골격근량 */
	@Schema(description = "골격근량 (kg, 적지 않았으면 null)")
	private BigDecimal muscle;

	/** 체지방률 */
	@Schema(description = "체지방률 (%, 적지 않았으면 null)")
	private BigDecimal fatRate;

}
