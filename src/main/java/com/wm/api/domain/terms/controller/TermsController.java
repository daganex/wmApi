package com.wm.api.domain.terms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.terms.dto.TermsResDTO;
import com.wm.api.domain.terms.service.TermsService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/** 약관 Controller */
@Tag(name = "약관")
@RestController
@RequiredArgsConstructor
public class TermsController {

	private final TermsService termsService;

	@Operation(summary = "약관 조회")
	@GetMapping("/v1/terms/detail")
	public ResponseEntity<ResDTO<TermsResDTO>> getTerms(@Parameter(description = "약관 종류 (SERVICE: 이용약관, PRIVACY: 개인정보처리방침)", example = "SERVICE") @RequestParam String termsType) {
		return ResDTO.toResponseEntity(termsService.getTerms(termsType));
	}

}
