package com.wm.api.domain.weight.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 체중 등록 요청 */
@Schema(description = "체중 등록 요청")
@Getter
@Setter
@ToString
public class WeightCreateReqDTO {

	/** 체중 날짜 */
	@Schema(description = "체중 날짜 (오늘까지만 가능)")
	@NotNull(message = "체중 날짜는 필수입니다.")
	@PastOrPresent(message = "체중 날짜는 오늘까지만 가능합니다.")
	private LocalDate weightDate;

	/** 체중 */
	@Schema(description = "체중 (kg, 소수 첫째 자리로 반올림해서 저장)", example = "80.5")
	@NotNull(message = "체중은 필수입니다.")
	@DecimalMin(value = "0.05", message = "체중은 0보다 커야 합니다.")
	@DecimalMax(value = "9999.9", message = "체중은 9999.9 이하만 가능합니다.")
	private BigDecimal weight;

	/** 골격근량 */
	@Schema(description = "골격근량 (kg, 적지 않으면 null)", example = "38.2")
	@DecimalMin(value = "0.05", message = "골격근량은 0보다 커야 합니다.")
	@DecimalMax(value = "9999.9", message = "골격근량은 9999.9 이하만 가능합니다.")
	private BigDecimal muscle;

	/** 체지방률 */
	@Schema(description = "체지방률 (%, 적지 않으면 null)", example = "17.4")
	@DecimalMin(value = "0.05", message = "체지방률은 0보다 커야 합니다.")
	@DecimalMax(value = "9999.9", message = "체지방률은 9999.9 이하만 가능합니다.")
	private BigDecimal fatRate;

}
