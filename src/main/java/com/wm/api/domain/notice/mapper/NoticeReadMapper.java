package com.wm.api.domain.notice.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.NoticeReadEntity;

/** 공지사항 열람 Mapper */
@Mapper
public interface NoticeReadMapper {

	/** 공지사항 열람 등록 */
	public int insertNoticeRead(NoticeReadEntity entity);

}
