package com.wm.api.domain.login.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JsonNode;

/** 구글 로그인 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class GoogleLoginService {

	private final RestClient restClient;

	@Value("${oauth.google.token-url}")
	private String tokenUrl;

	@Value("${oauth.google.user-url}")
	private String userUrl;

	@Value("${oauth.google.client-id}")
	private String clientId;

	@Value("${oauth.google.client-secret}")
	private String clientSecret;

	@Value("${oauth.google.redirect-uri}")
	private String redirectUri;

	/** 구글 회원 번호 조회 */
	public String getGoogleId(String code) {

		/* 요청 값 설정 */
		MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
		body.add("grant_type", "authorization_code");	// 인가 코드 방식
		body.add("client_id", clientId);				// 앱 키
		body.add("client_secret", clientSecret);		// 앱 비밀번호
		body.add("redirect_uri", redirectUri);			// 돌아올 주소
		body.add("code", code);							// 인가 코드

		try {

			/* 토큰 발급 */
			JsonNode token = restClient.post()
					.uri(tokenUrl)										// 토큰 발급 주소
					.contentType(MediaType.APPLICATION_FORM_URLENCODED)	// 요청 형식
					.body(body)											// 요청 값
					.retrieve()
					.body(JsonNode.class);

			String accessToken = token.required("access_token").asString();

			/* 회원 번호 조회 */
			JsonNode user = restClient.get()
					.uri(userUrl)											// 회원 조회 주소
					.headers(headers -> headers.setBearerAuth(accessToken))	// 발급받은 토큰
					.retrieve()
					.body(JsonNode.class);

			return user.required("sub").asString();

		} catch (RestClientException e) {

			log.warn("구글 로그인 실패: [ {} ]", e.getMessage());
			throw new ApiException(ApiErrorCode.LOGIN_FAILED);
		}
	}

}
