package com.my.oxquiz.member.service;

import com.my.oxquiz.member.dto.MemberDto;
import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.MemberStatus;
import com.my.oxquiz.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdminMemberService {

    private final MemberRepository memberRepository;

    /**
     * 전체 회원 목록 조회 (Entity 리스트 -> DTO 리스트 변환)
     */
    public List<MemberDto> findAllMembers() {
        List<MemberEntity> entityList = memberRepository.findAll();
        List<MemberDto> dtoList = new ArrayList<>();

        for (MemberEntity entity : entityList) {
            dtoList.add(MemberDto.toDto(entity));
        }

        return dtoList;
    }

    /**
     * 회원 승인 처리 (PENDING -> APPROVED)
     * @Transactional 안에서 엔티티의 필드 값을 변경하면 메서드가 끝날 때 JPA가 자동으로 UPDATE SQL 실행
     */
    @Transactional
    public void approveMember(Long id) {
        MemberEntity member = memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. id=" + id));

        member.setStatus(MemberStatus.APPROVED);
    }
}