package com.wm.api.domain.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.wm.api.common.entity.NoticeEntity;
import com.wm.api.domain.notice.dto.NoticeDTO;

/** 공지사항 Mapper */
@Mapper
public interface NoticeMapper {

	/** 공지사항 목록 조회 */
	public List<NoticeDTO> selectNoticeList(@Param("memberId") Long memberId);

	/** 공지사항 조회 */
	public NoticeEntity selectNotice(NoticeEntity entity);

}
