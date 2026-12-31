package com.wm.api.domain.inquiry.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.InquiryEntity;

/** 1:1 문의 Mapper */
@Mapper
public interface InquiryMapper {

	/** 문의 목록 조회 */
	public List<InquiryEntity> selectInquiryList(InquiryEntity entity);

	/** 문의 등록 */
	public int insertInquiry(InquiryEntity entity);

	/** 문의 수정 */
	public int updateInquiry(InquiryEntity entity);

	/** 문의 삭제 */
	public int deleteInquiry(InquiryEntity entity);

	/** 문의 답변 읽음 수정 */
	public int updateInquiryAnswerRead(InquiryEntity entity);

}
