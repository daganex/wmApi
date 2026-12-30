package com.wm.api.common.error;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.wm.api.common.response.ResDTO;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

/** 공통 예외 처리 */
@Slf4j
@RestControllerAdvice
public class ApiExceptionAdvice {

	/* 서비스에서 던진 예외 */
	@ExceptionHandler(ApiException.class)
	public ResponseEntity<ResDTO<Void>> handleApiException(ApiException e) {
		return ResDTO.toResponseEntity(e.getErrorCode());
	}

	/* 요청 값 오류 */
	@ExceptionHandler({
			HttpMediaTypeNotSupportedException.class,
			HttpMessageNotReadableException.class,
			MethodArgumentNotValidException.class,
			MethodArgumentTypeMismatchException.class,
			MissingServletRequestParameterException.class
	})
	public ResponseEntity<ResDTO<Void>> handleInvalidRequest(Exception e) {
		return ResDTO.toResponseEntity(ApiErrorCode.INVALID_REQUEST);
	}

	/* 없는 주소 */
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<ResDTO<Void>> handleNotFound(NoResourceFoundException e) {
		return ResDTO.toResponseEntity(ApiErrorCode.NOT_FOUND);
	}

	/* 지원하지 않는 요청 방식 */
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ResDTO<Void>> handleMethodNotAllowed(HttpRequestMethodNotSupportedException e) {
		return ResDTO.toResponseEntity(ApiErrorCode.METHOD_NOT_ALLOWED);
	}

	/* 그 밖의 예외 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ResDTO<Void>> handleException(HttpServletRequest request, Exception e) {
		log.error("[ERROR] {} {}", request.getMethod(), request.getRequestURI(), e);
		return ResDTO.toResponseEntity(ApiErrorCode.INTERNAL_SERVER_ERROR);
	}

}
