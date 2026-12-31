package com.wm.api.domain.terms.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.TermsEntity;

/** 약관 Mapper */
@Mapper
public interface TermsMapper {

	/** 시행 중인 약관 조회 */
	public TermsEntity selectTerms(TermsEntity entity);

}
