package com.wm.api.domain.member.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.wm.api.common.entity.MemberEntity;

/** 회원 Mapper */
@Mapper
public interface MemberMapper {

	/** 회원 조회 */
	public MemberEntity selectMember(MemberEntity entity);

	/** 번호로 회원 조회 */
	public MemberEntity selectMemberById(MemberEntity entity);

	/** 회원 등록 */
	public int insertMember(MemberEntity entity);

	/** 마지막 이용일 수정 */
	public int updateMemberLastDate(MemberEntity entity);

}
