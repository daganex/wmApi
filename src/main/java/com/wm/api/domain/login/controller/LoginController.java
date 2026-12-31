package com.wm.api.domain.login.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.login.dto.LoginRefreshReqDTO;
import com.wm.api.domain.login.dto.LoginReqDTO;
import com.wm.api.domain.login.dto.LoginResDTO;
import com.wm.api.domain.login.service.LoginService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** 로그인 Controller */
@Tag(name = "로그인")
@RestController
@RequiredArgsConstructor
public class LoginController {

	private final LoginService loginService;

	@Operation(summary = "로그인")
	@PostMapping("/v1/login")
	public ResponseEntity<ResDTO<LoginResDTO>> login(@RequestBody @Valid LoginReqDTO reqDTO) {
		return ResDTO.toResponseEntity(loginService.login(reqDTO));
	}

	@Operation(summary = "로그인 토큰 재발급")
	@PostMapping("/v1/login/refresh")
	public ResponseEntity<ResDTO<LoginResDTO>> refresh(@RequestBody @Valid LoginRefreshReqDTO reqDTO) {
		return ResDTO.toResponseEntity(loginService.refresh(reqDTO));
	}

}
