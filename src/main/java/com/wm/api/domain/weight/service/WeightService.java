package com.wm.api.domain.weight.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.wm.api.common.entity.WeightEntity;
import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;
import com.wm.api.domain.weight.dto.WeightCreateReqDTO;
import com.wm.api.domain.weight.dto.WeightDeleteReqDTO;
import com.wm.api.domain.weight.dto.WeightResDTO;
import com.wm.api.domain.weight.dto.WeightUpdateReqDTO;
import com.wm.api.domain.weight.mapper.WeightMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 체중 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class WeightService {

	private final WeightMapper weightMapper;

	/** 체중 목록 조회 */
	public List<WeightResDTO> getWeightList(Long memberId) {

		List<WeightResDTO> result = new ArrayList<>();

		/* 체중 조회 */
		WeightEntity searchEntity = new WeightEntity();
		searchEntity.setMemberId(memberId);

		List<WeightEntity> weightList = weightMapper.selectWeightList(searchEntity);

		/* 응답 값 설정 */
		for (WeightEntity weight : weightList) {

			WeightResDTO resDTO = new WeightResDTO();
			resDTO.setId(weight.getId());
			resDTO.setWeightDate(weight.getWeightDate());
			resDTO.setWeight(weight.getWeight());
			resDTO.setMuscle(weight.getMuscle());
			resDTO.setFatRate(weight.getFatRate());

			result.add(resDTO);
		}

		return result;
	}

	/** 체중 등록 */
	public void createWeight(Long memberId, WeightCreateReqDTO reqDTO) {

		/* 체중 등록 */
		WeightEntity insertEntity = new WeightEntity();
		insertEntity.setMemberId(memberId);
		insertEntity.setWeightDate(reqDTO.getWeightDate());
		insertEntity.setWeight(reqDTO.getWeight());
		insertEntity.setMuscle(reqDTO.getMuscle());
		insertEntity.setFatRate(reqDTO.getFatRate());

		try {

			weightMapper.insertWeight(insertEntity);

		} catch (DuplicateKeyException e) {

			throw new ApiException(ApiErrorCode.DUPLICATE_RECORD);
		}
	}

	/** 체중 수정 */
	public void updateWeight(Long memberId, WeightUpdateReqDTO reqDTO) {

		/* 체중 수정 */
		WeightEntity updateEntity = new WeightEntity();
		updateEntity.setId(reqDTO.getId());
		updateEntity.setMemberId(memberId);
		updateEntity.setWeight(reqDTO.getWeight());
		updateEntity.setMuscle(reqDTO.getMuscle());
		updateEntity.setFatRate(reqDTO.getFatRate());

		/* 내 기록이 아니거나 없는 기록 */
		if (weightMapper.updateWeight(updateEntity) == 0) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}
	}

	/** 체중 삭제 */
	public void deleteWeight(Long memberId, WeightDeleteReqDTO reqDTO) {

		/* 체중 삭제 */
		WeightEntity deleteEntity = new WeightEntity();
		deleteEntity.setId(reqDTO.getId());
		deleteEntity.setMemberId(memberId);

		/* 내 기록이 아니거나 없는 기록 */
		if (weightMapper.deleteWeight(deleteEntity) == 0) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}
	}

}
