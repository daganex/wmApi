package com.wm.api.domain.notice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.wm.api.common.entity.MemberEntity;
import com.wm.api.common.entity.NoticeEntity;
import com.wm.api.common.entity.NoticeReadEntity;
import com.wm.api.common.error.ApiErrorCode;
import com.wm.api.common.error.ApiException;
import com.wm.api.domain.member.mapper.MemberMapper;
import com.wm.api.domain.notice.dto.NoticeDTO;
import com.wm.api.domain.notice.dto.NoticeReadReqDTO;
import com.wm.api.domain.notice.dto.NoticeResDTO;
import com.wm.api.domain.notice.mapper.NoticeMapper;
import com.wm.api.domain.notice.mapper.NoticeReadMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** 공지사항 Service */
@Slf4j
@Service
@RequiredArgsConstructor
public class NoticeService {

	private final NoticeMapper noticeMapper;
	private final NoticeReadMapper noticeReadMapper;
	private final MemberMapper memberMapper;

	/** 공지사항 목록 조회 */
	public List<NoticeResDTO> getNoticeList(Long memberId) {

		List<NoticeResDTO> result = new ArrayList<>();

		/* 회원 조회 */
		MemberEntity searchEntity = new MemberEntity();
		searchEntity.setId(memberId);

		MemberEntity member = memberMapper.selectMemberById(searchEntity);

		/* 탈퇴한 회원 */
		if (member == null) {
			throw new ApiException(ApiErrorCode.UNAUTHORIZED);
		}

		/* 공지사항 조회 */
		List<NoticeDTO> noticeList = noticeMapper.selectNoticeList(memberId);

		/* 응답 값 설정 */
		for (NoticeDTO notice : noticeList) {

			NoticeResDTO resDTO = new NoticeResDTO();
			resDTO.setId(notice.getId());
			resDTO.setTitle(notice.getTitle());
			resDTO.setContent(notice.getContent());
			resDTO.setOpenDate(notice.getOpenDate());
			resDTO.setUnread(notice.getNoticeReadId() == null && notice.getOpenDate().isAfter(member.getCreatedDate()));

			result.add(resDTO);
		}

		return result;
	}

	/** 공지사항 읽음 처리 */
	public void readNotice(Long memberId, NoticeReadReqDTO reqDTO) {

		/* 공지사항 조회 */
		NoticeEntity searchEntity = new NoticeEntity();
		searchEntity.setId(reqDTO.getNoticeId());

		if (noticeMapper.selectNotice(searchEntity) == null) {
			throw new ApiException(ApiErrorCode.INVALID_REQUEST);
		}

		/* 공지사항 열람 등록 */
		NoticeReadEntity insertEntity = new NoticeReadEntity();
		insertEntity.setMemberId(memberId);
		insertEntity.setNoticeId(reqDTO.getNoticeId());

		try {

			noticeReadMapper.insertNoticeRead(insertEntity);

		} catch (DuplicateKeyException e) {

			log.info("이미 읽은 공지사항: [ {} ]", reqDTO.getNoticeId());
		}
	}

}
