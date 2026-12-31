package com.wm.api.domain.weight.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.WeightEntity;

/** 체중 Mapper */
@Mapper
public interface WeightMapper {

	/** 체중 목록 조회 */
	public List<WeightEntity> selectWeightList(WeightEntity entity);

	/** 체중 등록 */
	public int insertWeight(WeightEntity entity);

	/** 체중 수정 */
	public int updateWeight(WeightEntity entity);

	/** 체중 삭제 */
	public int deleteWeight(WeightEntity entity);

}
