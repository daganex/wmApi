package com.wm.api.domain.faq.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.FaqEntity;

/** 자주 묻는 질문 Mapper */
@Mapper
public interface FaqMapper {

	/** 자주 묻는 질문 목록 조회 */
	public List<FaqEntity> selectFaqList();

}
