package com.wm.api.common.aop;

import java.lang.reflect.Parameter;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import com.wm.api.common.error.ApiException;
import com.wm.api.common.response.ResDTO;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

/** 요청, 응답 로그 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class ApiLogAop {

	/** 비밀번호, 토큰 필드 */
	private static final String SECRET_FIELD = "(?i)\"(\\w*(?:password|token)\\w*)\":\"(?:[^\"\\\\]|\\\\.)*\"";

	private final HttpServletRequest request;
	private final JsonMapper jsonMapper;

	@Around("execution(public * com.wm.api.domain..controller..*(..))")
	public Object logApi(ProceedingJoinPoint joinPoint) throws Throwable {

		/* 요청 정보 */
		String url   = request.getMethod() + " " + request.getRequestURI();
		String query = request.getQueryString() == null ? "" : "?" + request.getQueryString();
		String ip    = request.getHeader("X-Forwarded-For");
		if (ip == null) {
			ip = request.getRemoteAddr();
		}
		String memberId = request.getRemoteUser() == null ? "-" : request.getRemoteUser();

		/* 요청 로그 */
		log.info("[REQ] {}{} | {} | {} | {}", url, query, ip, memberId, toJson(getRequestBody(joinPoint)));

		long start = System.currentTimeMillis();

		try {

			/* 컨트롤러 실행 */
			Object result = joinPoint.proceed();

			/* 성공 로그 */
			long time = System.currentTimeMillis() - start;
			log.info("[RES] {} | {}ms | {}", url, time, toJson(getResponseBody(result)));

			return result;

		} catch (ApiException e) {

			/* 실패 로그 */
			long time = System.currentTimeMillis() - start;
			log.info("[RES] {} | {}ms | {} {}", url, time, e.getErrorCode().getCode(), e.getMessage());

			throw e;
		}
	}

	/** 요청 본문 조회 */
	private Object getRequestBody(ProceedingJoinPoint joinPoint) {

		MethodSignature signature  = (MethodSignature) joinPoint.getSignature();
		Parameter[]     parameters = signature.getMethod().getParameters();
		Object[]        values     = joinPoint.getArgs();

		for (int i = 0; i < parameters.length; i++) {
			if (parameters[i].isAnnotationPresent(RequestBody.class)) {
				return values[i];
			}
		}

		return null;
	}

	/** 응답 본문 조회, 파일 응답은 제외 */
	private Object getResponseBody(Object result) {

		if (result instanceof ResponseEntity<?> response && response.getBody() instanceof ResDTO<?>) {
			return response.getBody();
		}

		return null;
	}

	/** JSON 변환, 비밀번호와 토큰은 가림 */
	private String toJson(Object value) {

		if (value == null) {
			return "-";
		}

		try {

			String json = jsonMapper.writeValueAsString(value);
			return json.replaceAll(SECRET_FIELD, "\"$1\":\"***\"");

		} catch (JacksonException e) {

			return "JSON 변환 실패";
		}
	}

}
