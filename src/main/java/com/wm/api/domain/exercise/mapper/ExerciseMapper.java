package com.wm.api.domain.exercise.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.ExerciseEntity;

/** 운동 종목 Mapper */
@Mapper
public interface ExerciseMapper {

	/** 운동 종목 목록 조회 */
	public List<ExerciseEntity> selectExerciseList();

}
