package com.wm.api.domain.login.service;

import org.springframework.stereotype.Service;

import com.wm.api.common.entity.MemberEntity;
import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;
import com.wm.api.common.jwt.JwtProvider;
import com.wm.api.domain.login.dto.LoginRefreshReqDTO;
import com.wm.api.domain.login.dto.LoginReqDTO;
import com.wm.api.domain.login.dto.LoginResDTO;
import com.wm.api.domain.member.mapper.MemberMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 로그인 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class LoginService {

	/* 로그인 종류 */
	private static final String KAKAO  = "KAKAO";
	private static final String GOOGLE = "GOOGLE";

	/* 로그인 결과 */
	private static final String LOGIN = "LOGIN";
	private static final String JOIN  = "JOIN";
	private static final String STOP  = "STOP";

	private final KakaoLoginService kakaoLoginService;
	private final GoogleLoginService googleLoginService;
	private final MemberMapper memberMapper;
	private final JwtProvider jwtProvider;

	/** 로그인 */
	public LoginResDTO login(LoginReqDTO reqDTO) {

		LoginResDTO result    = new LoginResDTO();
		String      loginType = reqDTO.getLoginType();
		String      socialId;

		/* 카카오, 구글 회원 번호 조회 */
		if (KAKAO.equals(loginType)) {
			socialId = kakaoLoginService.getKakaoId(reqDTO.getCode());
		} else if (GOOGLE.equals(loginType)) {
			socialId = googleLoginService.getGoogleId(reqDTO.getCode());
		} else {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}

		/* 회원 조회 */
		MemberEntity searchEntity = new MemberEntity();
		searchEntity.setLoginType(loginType);
		searchEntity.setSocialId(socialId);

		MemberEntity member = memberMapper.selectMember(searchEntity);

		/* 회원가입 필요 */
		if (member == null) {
			result.setResult(JOIN);
			result.setJoinToken(jwtProvider.createJoinToken(loginType, socialId));
			return result;
		}

		/* 이용 정지 */
		if (member.getDisabled()) {
			result.setResult(STOP);
			result.setAccessToken(jwtProvider.createAccessToken(member.getId()));
			result.setRefreshToken(jwtProvider.createRefreshToken(member.getId()));
			return result;
		}

		/* 마지막 이용일 수정 */
		memberMapper.updateMemberLastDate(member);

		/* 응답 값 설정 */
		result.setResult(LOGIN);
		result.setAccessToken(jwtProvider.createAccessToken(member.getId()));
		result.setRefreshToken(jwtProvider.createRefreshToken(member.getId()));

		return result;
	}

	/** 로그인 토큰 재발급 */
	public LoginResDTO refresh(LoginRefreshReqDTO reqDTO) {

		LoginResDTO result = new LoginResDTO();

		/* 재발급 토큰 확인 */
		Long memberId = jwtProvider.getRefreshMemberId(reqDTO.getRefreshToken());

		if (memberId == null) {
			throw new ApiException(ApiErrorCode.UNAUTHORIZED);
		}

		/* 회원 조회 */
		MemberEntity searchEntity = new MemberEntity();
		searchEntity.setId(memberId);

		MemberEntity member = memberMapper.selectMemberById(searchEntity);

		/* 탈퇴한 회원 */
		if (member == null) {
			throw new ApiException(ApiErrorCode.UNAUTHORIZED);
		}

		/* 이용 정지 */
		if (member.getDisabled()) {
			result.setResult(STOP);
			result.setAccessToken(jwtProvider.createAccessToken(member.getId()));
			result.setRefreshToken(jwtProvider.createRefreshToken(member.getId()));
			return result;
		}

		/* 마지막 이용일 수정 */
		memberMapper.updateMemberLastDate(member);

		/* 응답 값 설정 */
		result.setResult(LOGIN);
		result.setAccessToken(jwtProvider.createAccessToken(member.getId()));
		result.setRefreshToken(jwtProvider.createRefreshToken(member.getId()));

		return result;
	}

}
