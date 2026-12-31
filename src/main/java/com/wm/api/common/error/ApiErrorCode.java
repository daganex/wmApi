package com.wm.api.common.error;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/** 에러코드 */
@Getter
@RequiredArgsConstructor
public enum ApiErrorCode {

	// 400
	INVALID_REQUEST       (HttpStatus.BAD_REQUEST,           "E40000", "요청 값을 확인해 주세요."),
	LOGIN_FAILED          (HttpStatus.BAD_REQUEST,           "E40001", "로그인에 실패했어요. 다시 시도해 주세요."),
	INVALID_JOIN_TOKEN    (HttpStatus.BAD_REQUEST,           "E40002", "다시 로그인해 주세요."),
	BANNED_NICKNAME       (HttpStatus.BAD_REQUEST,           "E40003", "사용할 수 없는 닉네임이에요"),
	DUPLICATE_NICKNAME    (HttpStatus.BAD_REQUEST,           "E40004", "이미 쓰는 닉네임이에요"),
	DUPLICATE_RECORD      (HttpStatus.BAD_REQUEST,           "E40005", "이미 기록이 있는 날이에요"),
	WAITING_INQUIRY       (HttpStatus.BAD_REQUEST,           "E40006", "답변을 받으면 새로 문의할 수 있어요"),

	// 401
	UNAUTHORIZED          (HttpStatus.UNAUTHORIZED,          "E40100", "로그인이 필요해요."),

	// 403
	STOPPED_MEMBER        (HttpStatus.FORBIDDEN,             "E40300", "이용이 정지된 계정이에요"),

	// 404
	NOT_FOUND             (HttpStatus.NOT_FOUND,             "E40400", "요청한 주소를 찾을 수 없어요."),

	// 405
	METHOD_NOT_ALLOWED    (HttpStatus.METHOD_NOT_ALLOWED,    "E40500", "지원하지 않는 요청 방식이에요."),

	// 500
	INTERNAL_SERVER_ERROR (HttpStatus.INTERNAL_SERVER_ERROR, "E50000", "잠시 후 다시 시도해 주세요.");

	private final HttpStatus status;
	private final String code;
	private final String message;

}
