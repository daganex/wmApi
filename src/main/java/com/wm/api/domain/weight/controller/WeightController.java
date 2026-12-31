package com.wm.api.domain.weight.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.weight.dto.WeightCreateReqDTO;
import com.wm.api.domain.weight.dto.WeightDeleteReqDTO;
import com.wm.api.domain.weight.dto.WeightResDTO;
import com.wm.api.domain.weight.dto.WeightUpdateReqDTO;
import com.wm.api.domain.weight.service.WeightService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** 체중 Controller */
@Tag(name = "체중")
@RestController
@RequiredArgsConstructor
public class WeightController {

	private final WeightService weightService;

	@Operation(summary = "체중 목록 조회")
	@GetMapping("/v1/weight/list")
	public ResponseEntity<ResDTO<List<WeightResDTO>>> getWeightList(@AuthenticationPrincipal Long memberId) {
		return ResDTO.toResponseEntity(weightService.getWeightList(memberId));
	}

	@Operation(summary = "체중 등록")
	@PostMapping("/v1/weight/create")
	public ResponseEntity<ResDTO<Void>> createWeight(@AuthenticationPrincipal Long memberId, @RequestBody @Valid WeightCreateReqDTO reqDTO) {
		weightService.createWeight(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

	@Operation(summary = "체중 수정")
	@PostMapping("/v1/weight/update")
	public ResponseEntity<ResDTO<Void>> updateWeight(@AuthenticationPrincipal Long memberId, @RequestBody @Valid WeightUpdateReqDTO reqDTO) {
		weightService.updateWeight(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

	@Operation(summary = "체중 삭제")
	@PostMapping("/v1/weight/delete")
	public ResponseEntity<ResDTO<Void>> deleteWeight(@AuthenticationPrincipal Long memberId, @RequestBody @Valid WeightDeleteReqDTO reqDTO) {
		weightService.deleteWeight(memberId, reqDTO);
		return ResDTO.toResponseEntity();
	}

}
