package com.wm.api.common.config;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/** 헬스체크 Controller */
@Tag(name = "헬스체크")
@RestController
public class HealthCheckController {

	@Operation(summary = "헬스체크")
	@GetMapping("/health")
	public String healthCheck() {
		return "200";
	}

}
