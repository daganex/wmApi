package com.wm.api.common.response;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.wm.api.common.error.ApiErrorCode;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공통 응답 */
@Schema(description = "공통 응답")
@Getter
@Setter
@ToString
public class ResDTO<T> {

	/** 응답일시 */
	@Schema(description = "응답일시")
	private LocalDateTime timestamp = LocalDateTime.now();

	/** HTTP 상태 */
	@Schema(description = "HTTP 상태")
	private int status;

	/** 에러코드 */
	@Schema(description = "에러코드")
	private String errorCode;

	/** 에러 메시지 */
	@Schema(description = "에러 메시지")
	private String errorMessage;

	/** 응답 값 */
	@Schema(description = "응답 값")
	private T data;

	/**
	 * 성공 응답
	 *
	 * @param value ( T ) 응답 값
	 * @return ( ResponseEntity ) 공통 응답
	 */
	public static <T> ResponseEntity<ResDTO<T>> toResponseEntity(T value) {
		ResDTO<T> resDTO = new ResDTO<>();
		resDTO.setStatus(HttpStatus.OK.value());
		resDTO.setData(value);

		return ResponseEntity.status(HttpStatus.OK).body(resDTO);
	}

	/**
	 * 성공 응답, 응답 값 없음
	 *
	 * @return ( ResponseEntity ) 공통 응답
	 */
	public static ResponseEntity<ResDTO<Void>> toResponseEntity() {
		ResDTO<Void> resDTO = new ResDTO<>();
		resDTO.setStatus(HttpStatus.OK.value());

		return ResponseEntity.status(HttpStatus.OK).body(resDTO);
	}

	/**
	 * 실패 응답
	 *
	 * @param errorCode ( ApiErrorCode ) 에러코드
	 * @return ( ResponseEntity ) 공통 응답
	 */
	public static ResponseEntity<ResDTO<Void>> toResponseEntity(ApiErrorCode errorCode) {
		ResDTO<Void> resDTO = new ResDTO<>();
		resDTO.setStatus(errorCode.getStatus().value());
		resDTO.setErrorCode(errorCode.getCode());
		resDTO.setErrorMessage(errorCode.getMessage());

		return ResponseEntity.status(errorCode.getStatus()).body(resDTO);
	}

}
