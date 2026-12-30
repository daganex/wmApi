package com.wm.api.domain.exercise.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wm.api.common.response.ResDTO;
import com.wm.api.domain.exercise.dto.ExerciseResDTO;
import com.wm.api.domain.exercise.service.ExerciseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/** 운동 종목 Controller */
@Tag(name = "운동 종목")
@RestController
@RequiredArgsConstructor
public class ExerciseController {

	private final ExerciseService exerciseService;

	@Operation(summary = "운동 종목 목록 조회")
	@GetMapping("/v1/exercise/list")
	public ResponseEntity<ResDTO<List<ExerciseResDTO>>> getExerciseList() {
		return ResDTO.toResponseEntity(exerciseService.getExerciseList());
	}

}
