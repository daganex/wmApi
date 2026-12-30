package com.wm.api.common.config;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** 헬스체크 Controller */
@RestController
public class HealthCheckController {

	@GetMapping("/health")
	public String healthCheck() {
		return "200";
	}

}
