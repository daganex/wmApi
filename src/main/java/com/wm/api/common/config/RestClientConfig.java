package com.wm.api.common.config;

import java.net.http.HttpClient;
import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

/** 외부 API 호출 설정 */
@Configuration
public class RestClientConfig {

	@Bean
	public RestClient restClient() {

		HttpClient httpClient = HttpClient.newBuilder()
				.connectTimeout(Duration.ofSeconds(3))	// 연결 대기 시간
				.build();

		JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
		requestFactory.setReadTimeout(Duration.ofSeconds(5)); // 응답 대기 시간

		return RestClient.builder().requestFactory(requestFactory).build();
	}

}
