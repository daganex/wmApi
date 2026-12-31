package com.wm.api.domain.inquiry.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wm.api.common.entity.InquiryEntity;
import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;
import com.wm.api.domain.inquiry.dto.InquiryCreateReqDTO;
import com.wm.api.domain.inquiry.dto.InquiryDeleteReqDTO;
import com.wm.api.domain.inquiry.dto.InquiryReadReqDTO;
import com.wm.api.domain.inquiry.dto.InquiryResDTO;
import com.wm.api.domain.inquiry.dto.InquiryUpdateReqDTO;
import com.wm.api.domain.inquiry.mapper.InquiryMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 1:1 문의 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class InquiryService {

	private final InquiryMapper inquiryMapper;

	/** 문의 목록 조회 */
	public List<InquiryResDTO> getInquiryList(Long memberId) {

		List<InquiryResDTO> result = new ArrayList<>();

		/* 문의 조회 */
		InquiryEntity searchEntity = new InquiryEntity();
		searchEntity.setMemberId(memberId);

		List<InquiryEntity> inquiryList = inquiryMapper.selectInquiryList(searchEntity);

		/* 응답 값 설정 */
		for (InquiryEntity inquiry : inquiryList) {

			InquiryResDTO resDTO = new InquiryResDTO();
			resDTO.setId(inquiry.getId());
			resDTO.setContent(inquiry.getContent());
			resDTO.setAnswer(inquiry.getAnswer());
			resDTO.setCreatedDate(inquiry.getCreatedDate());
			resDTO.setUnread(inquiry.getAnswerDate() != null && !inquiry.getAnswerRead());

			result.add(resDTO);
		}

		return result;
	}

	/** 문의 등록 */
	public void createInquiry(Long memberId, InquiryCreateReqDTO reqDTO) {

		/* 문의 등록 */
		InquiryEntity insertEntity = new InquiryEntity();
		insertEntity.setMemberId(memberId);
		insertEntity.setContent(reqDTO.getContent());

		/* 답변을 기다리는 문의가 있음 */
		if (inquiryMapper.insertInquiry(insertEntity) == 0) {
			throw new ApiException(ApiErrorCode.WAITING_INQUIRY);
		}
	}

	/** 문의 수정 */
	public void updateInquiry(Long memberId, InquiryUpdateReqDTO reqDTO) {

		/* 문의 수정 */
		InquiryEntity updateEntity = new InquiryEntity();
		updateEntity.setId(reqDTO.getId());
		updateEntity.setMemberId(memberId);
		updateEntity.setContent(reqDTO.getContent());

		/* 내 문의가 아니거나 이미 답변을 받은 문의 */
		if (inquiryMapper.updateInquiry(updateEntity) == 0) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}
	}

	/** 문의 삭제 */
	public void deleteInquiry(Long memberId, InquiryDeleteReqDTO reqDTO) {

		/* 문의 삭제 */
		InquiryEntity deleteEntity = new InquiryEntity();
		deleteEntity.setId(reqDTO.getId());
		deleteEntity.setMemberId(memberId);

		/* 내 문의가 아니거나 없는 문의 */
		if (inquiryMapper.deleteInquiry(deleteEntity) == 0) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}
	}

	/** 문의 답변 읽음 처리 */
	public void readInquiry(Long memberId, InquiryReadReqDTO reqDTO) {

		/* 문의 답변 읽음 수정 */
		InquiryEntity updateEntity = new InquiryEntity();
		updateEntity.setId(reqDTO.getId());
		updateEntity.setMemberId(memberId);

		/* 내 문의가 아니거나 답변을 받기 전인 문의 */
		if (inquiryMapper.updateInquiryAnswerRead(updateEntity) == 0) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}
	}

}
