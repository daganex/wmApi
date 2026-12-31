package com.wm.api.domain.member.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.wm.api.common.entity.MemberEntity;
import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;
import com.wm.api.common.jwt.JwtProvider;
import com.wm.api.domain.banword.mapper.BanWordMapper;
import com.wm.api.domain.login.dto.LoginResDTO;
import com.wm.api.domain.member.dto.MemberJoinReqDTO;
import com.wm.api.domain.member.mapper.MemberMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 회원 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

	/* 로그인 결과 */
	private static final String LOGIN = "LOGIN";

	private final MemberMapper memberMapper;
	private final BanWordMapper banWordMapper;
	private final JwtProvider jwtProvider;

	/** 회원가입 */
	public LoginResDTO join(MemberJoinReqDTO reqDTO) {

		LoginResDTO result = new LoginResDTO();

		/* 가입 토큰 확인 */
		MemberEntity insertEntity = jwtProvider.getJoinMember(reqDTO.getJoinToken());

		if (insertEntity == null) {
			throw new ApiException(ApiErrorCode.INVALID_JOIN_TOKEN);
		}

		/* 이미 가입한 회원 */
		if (memberMapper.selectMember(insertEntity) != null) {
			throw new ApiException(ApiErrorCode.INVALID_JOIN_TOKEN);
		}

		/* 금지어 확인 */
		if (banWordMapper.selectBanWord(reqDTO.getNickname()) != null) {
			throw new ApiException(ApiErrorCode.BANNED_NICKNAME);
		}

		/* 회원 등록 */
		insertEntity.setNickname(reqDTO.getNickname());

		try {

			memberMapper.insertMember(insertEntity);

		} catch (DuplicateKeyException e) {

			throw new ApiException(ApiErrorCode.DUPLICATE_NICKNAME);
		}

		/* 응답 값 설정 */
		result.setResult(LOGIN);
		result.setAccessToken(jwtProvider.createAccessToken(insertEntity.getId()));
		result.setRefreshToken(jwtProvider.createRefreshToken(insertEntity.getId()));

		return result;
	}

}
