package com.wm.api.domain.exercise.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 운동 종목 응답 */
@Schema(description = "운동 종목 응답")
@Getter
@Setter
@ToString
public class ExerciseResDTO {

	/** 번호 */
	@Schema(description = "번호")
	private Long id;

	/** 종목 이름 */
	@Schema(description = "종목 이름")
	private String name;

	/** 부위 */
	@Schema(description = "부위 (CHEST: 가슴, BACK: 등, SHOULDER: 어깨, ARM: 팔, LEG: 하체, ABS: 복근, FULL: 전신)")
	private String part;

	/** 기구 */
	@Schema(description = "기구 (BARBELL: 바벨, DUMBBELL: 덤벨, KETTLEBELL: 케틀벨, MACHINE: 머신, CABLE: 케이블, BODYWEIGHT: 맨몸, ETC: 기타)")
	private String equipment;

	/** 자극 부위 */
	@Schema(description = "자극 부위 (쉼표로 구분)")
	private String target;

	/** 다른 이름 */
	@Schema(description = "다른 이름 (쉼표로 구분)")
	private String alias;

	/** 운동 GIF 주소 */
	@Schema(description = "운동 GIF 주소")
	private String imageUrl;

	/** 운동 방법 */
	@Schema(description = "운동 방법 (줄바꿈으로 구분)")
	private String guide;

}
