package com.wm.api.domain.banword.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/** 금지어 Mapper */
@Mapper
public interface BanWordMapper {

	/** 글에 들어 있는 금지어 조회 */
	public String selectBanWord(@Param("text") String text);

}
