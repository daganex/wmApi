package com.wm.api.common.response;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.wm.api.common.error.ApiErrorCode;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/** 공통 응답 */
@Getter
@Setter
@ToString
public class ResVO<T> {

	/** 응답일시 */
	private LocalDateTime timestamp = LocalDateTime.now();

	/** HTTP 상태 */
	private int status;

	/** 에러코드 */
	private String errorCode;

	/** 에러 메시지 */
	private String errorMessage;

	/** 응답 값 */
	private T data;

	/**
	 * 성공 응답
	 *
	 * @param value ( T ) 응답 값
	 * @return ( ResponseEntity ) 공통 응답
	 */
	public static <T> ResponseEntity<ResVO<T>> toResponseEntity(T value) {
		ResVO<T> resVO = new ResVO<>();
		resVO.setStatus(HttpStatus.OK.value());
		resVO.setData(value);

		return ResponseEntity.status(HttpStatus.OK).body(resVO);
	}

	/**
	 * 실패 응답
	 *
	 * @param errorCode ( ApiErrorCode ) 에러코드
	 * @return ( ResponseEntity ) 공통 응답
	 */
	public static ResponseEntity<ResVO<Void>> toResponseEntity(ApiErrorCode errorCode) {
		ResVO<Void> resVO = new ResVO<>();
		resVO.setStatus(errorCode.getStatus().value());
		resVO.setErrorCode(errorCode.getCode());
		resVO.setErrorMessage(errorCode.getMessage());

		return ResponseEntity.status(errorCode.getStatus()).body(resVO);
	}

}
