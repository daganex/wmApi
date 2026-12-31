package com.wm.api.domain.faq.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.faq.dto.FaqResDTO;
import com.wm.api.domain.faq.service.FaqService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/** 자주 묻는 질문 Controller */
@Tag(name = "자주 묻는 질문")
@RestController
@RequiredArgsConstructor
public class FaqController {

	private final FaqService faqService;

	@Operation(summary = "자주 묻는 질문 목록 조회")
	@GetMapping("/v1/faq/list")
	public ResponseEntity<ResDTO<List<FaqResDTO>>> getFaqList() {
		return ResDTO.toResponseEntity(faqService.getFaqList());
	}

}
