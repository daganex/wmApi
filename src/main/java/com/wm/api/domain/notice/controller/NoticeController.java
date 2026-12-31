package com.wm.api.domain.notice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.notice.dto.NoticeReadReqDTO;
import com.wm.api.domain.notice.dto.NoticeResDTO;
import com.wm.api.domain.notice.service.NoticeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** 공지사항 Controller */
@Tag(name = "공지사항")
@RestController
@RequiredArgsConstructor
public class NoticeController {

	private final NoticeService noticeService;

	@Operation(summary = "공지사항 목록 조회")
	@GetMapping("/v1/notice/list")
	public ResponseEntity<ResDTO<List<NoticeResDTO>>> getNoticeList(@AuthenticationPrincipal Long memberId) {
		return ResDTO.toResponseEntity(noticeService.getNoticeList(memberId));
	}

	@Operation(summary = "공지사항 읽음 처리")
	@PostMapping("/v1/notice/read")
	public ResponseEntity<ResDTO<Void>> readNotice(@AuthenticationPrincipal Long memberId, @RequestBody @Valid NoticeReadReqDTO reqDTO) {
		noticeService.readNotice(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

}
