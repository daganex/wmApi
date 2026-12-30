package com.wm.api.domain.exercise.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wm.api.common.entity.ExerciseEntity;
import com.wm.api.domain.exercise.dto.ExerciseResDTO;
import com.wm.api.domain.exercise.mapper.ExerciseMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 운동 종목 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class ExerciseService {

	private final ExerciseMapper exerciseMapper;

	/** 운동 종목 목록 조회 */
	public List<ExerciseResDTO> getExerciseList() {

		List<ExerciseResDTO> result = new ArrayList<>();

		/* 운동 종목 조회 */
		List<ExerciseEntity> exerciseList = exerciseMapper.selectExerciseList();

		/* 응답 값 설정 */
		for (ExerciseEntity exercise : exerciseList) {

			ExerciseResDTO resDTO = new ExerciseResDTO();
			resDTO.setId(exercise.getId());
			resDTO.setName(exercise.getName());
			resDTO.setPart(exercise.getPart());
			resDTO.setEquipment(exercise.getEquipment());
			resDTO.setTarget(exercise.getTarget());
			resDTO.setAlias(exercise.getAlias());
			resDTO.setImageUrl(exercise.getImageUrl());
			resDTO.setGuide(exercise.getGuide());

			result.add(resDTO);
		}

		return result;
	}

}
