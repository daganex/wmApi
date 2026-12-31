package com.wm.api.domain.terms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wm.api.common.entity.TermsEntity;
import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;
import com.wm.api.domain.terms.dto.TermsResDTO;
import com.wm.api.domain.terms.mapper.TermsMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 약관 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class TermsService {

	/* 약관 종류 */
	private static final List<String> TERMS_TYPES = List.of("SERVICE", "PRIVACY");

	private final TermsMapper termsMapper;

	/** 약관 조회 */
	public TermsResDTO getTerms(String termsType) {

		TermsResDTO result = new TermsResDTO();

		/* 약관 종류 확인 */
		if (!TERMS_TYPES.contains(termsType)) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}

		/* 약관 조회 */
		TermsEntity searchEntity = new TermsEntity();
		searchEntity.setTermsType(termsType);

		TermsEntity terms = termsMapper.selectTerms(searchEntity);

		/* 등록한 약관 없음 */
		if (terms == null) {
			return result;
		}

		/* 응답 값 설정 */
		result.setContent(terms.getContent());
		result.setCreatedDate(terms.getCreatedDate());

		return result;
	}

}
