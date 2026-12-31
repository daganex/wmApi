package com.wm.api.domain.faq.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wm.api.common.entity.FaqEntity;
import com.wm.api.domain.faq.dto.FaqResDTO;
import com.wm.api.domain.faq.mapper.FaqMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 자주 묻는 질문 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class FaqService {

	private final FaqMapper faqMapper;

	/** 자주 묻는 질문 목록 조회 */
	public List<FaqResDTO> getFaqList() {

		List<FaqResDTO> result = new ArrayList<>();

		/* 자주 묻는 질문 조회 */
		List<FaqEntity> faqList = faqMapper.selectFaqList();

		/* 응답 값 설정 */
		for (FaqEntity faq : faqList) {

			FaqResDTO resDTO = new FaqResDTO();
			resDTO.setId(faq.getId());
			resDTO.setQuestion(faq.getQuestion());
			resDTO.setAnswer(faq.getAnswer());

			result.add(resDTO);
		}

		return result;
	}

}
