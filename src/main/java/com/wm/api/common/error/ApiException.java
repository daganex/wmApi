package com.wm.api.common.error;

import lombok.Getter;

/** 서비스에서 던지는 예외 */
@Getter
public class ApiException extends RuntimeException {

	private final ApiErrorCode errorCode;

	public ApiException(ApiErrorCode apiErrorCode) {
		super(apiErrorCode.getMessage());
		errorCode = apiErrorCode;
	}

}
