package com.wm.api.domain.inquiry.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.inquiry.dto.InquiryCreateReqDTO;
import com.wm.api.domain.inquiry.dto.InquiryDeleteReqDTO;
import com.wm.api.domain.inquiry.dto.InquiryReadReqDTO;
import com.wm.api.domain.inquiry.dto.InquiryResDTO;
import com.wm.api.domain.inquiry.dto.InquiryUpdateReqDTO;
import com.wm.api.domain.inquiry.service.InquiryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** 1:1 문의 Controller */
@Tag(name = "1:1 문의")
@RestController
@RequiredArgsConstructor
public class InquiryController {

	private final InquiryService inquiryService;

	@Operation(summary = "문의 목록 조회")
	@GetMapping("/v1/inquiry/list")
	public ResponseEntity<ResDTO<List<InquiryResDTO>>> getInquiryList(@AuthenticationPrincipal Long memberId) {
		return ResDTO.toResponseEntity(inquiryService.getInquiryList(memberId));
	}

	@Operation(summary = "문의 등록")
	@PostMapping("/v1/inquiry/create")
	public ResponseEntity<ResDTO<Void>> createInquiry(@AuthenticationPrincipal Long memberId, @RequestBody @Valid InquiryCreateReqDTO reqDTO) {
		inquiryService.createInquiry(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

	@Operation(summary = "문의 수정")
	@PostMapping("/v1/inquiry/update")
	public ResponseEntity<ResDTO<Void>> updateInquiry(@AuthenticationPrincipal Long memberId, @RequestBody @Valid InquiryUpdateReqDTO reqDTO) {
		inquiryService.updateInquiry(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

	@Operation(summary = "문의 삭제")
	@PostMapping("/v1/inquiry/delete")
	public ResponseEntity<ResDTO<Void>> deleteInquiry(@AuthenticationPrincipal Long memberId, @RequestBody @Valid InquiryDeleteReqDTO reqDTO) {
		inquiryService.deleteInquiry(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

	@Operation(summary = "문의 답변 읽음 처리")
	@PostMapping("/v1/inquiry/read")
	public ResponseEntity<ResDTO<Void>> readInquiry(@AuthenticationPrincipal Long memberId, @RequestBody @Valid InquiryReadReqDTO reqDTO) {
		inquiryService.readInquiry(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

}
