package com.wm.api.domain.member.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.login.dto.LoginResDTO;
import com.wm.api.domain.member.dto.MemberJoinReqDTO;
import com.wm.api.domain.member.service.MemberService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** 회원 Controller */
@Tag(name = "회원")
@RestController
@RequiredArgsConstructor
public class MemberController {

	private final MemberService memberService;

	@Operation(summary = "회원가입")
	@PostMapping("/v1/member/join")
	public ResponseEntity<ResDTO<LoginResDTO>> join(@RequestBody @Valid MemberJoinReqDTO reqDTO) {
		return ResDTO.toResponseEntity(memberService.join(reqDTO));
	}

}
