package com.my.oxquiz.member.service;

import com.my.oxquiz.member.dto.MemberDto;
import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.MemberStatus;
import com.my.oxquiz.member.entity.RoleType;
import com.my.oxquiz.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdminMemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    // 전체 회원 목록 조회 (Entity 리스트 -> DTO 리스트 변환)
    public List<MemberDto> findAllMembers() {
        List<MemberEntity> entityList = memberRepository.findAll();
        List<MemberDto> dtoList = new ArrayList<>();

        for (MemberEntity entity : entityList) {
            dtoList.add(MemberDto.toDto(entity));
        }

        return dtoList;
    }

    // 회원 단건 조회 (비밀번호 변경 화면 출력용)
    public MemberDto findMemberById(Long id) {
        MemberEntity member = memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. id=" + id));

        return MemberDto.toDto(member);
    }

    // 회원 승인 처리 (PENDING -> APPROVED)
    @Transactional
    public void approveMember(Long id) {
        MemberEntity member = memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. id=" + id));

        member.setStatus(MemberStatus.APPROVED);
    }

    // 관리자에 의한 회원 비밀번호 변경 (초기화)
    @Transactional
    public void updateMemberPassword(Long id, String newPassword, String confirmPassword) {
        if (newPassword == null || newPassword.isBlank()) {
            throw new IllegalArgumentException("새 비밀번호를 입력해주세요.");
        }
        if (confirmPassword == null || confirmPassword.isBlank()) {
            throw new IllegalArgumentException("새 비밀번호 확인을 입력해주세요.");
        }
        if (!newPassword.equals(confirmPassword)) {
            throw new IllegalArgumentException("새 비밀번호와 비밀번호 확인이 일치하지 않습니다.");
        }

        MemberEntity member = memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. id=" + id));

        member.setPassword(passwordEncoder.encode(newPassword));
    }

    // 회원 삭제 (관리자 본인 및 ADMIN 계정 삭제 차단)
    @Transactional
    public void deleteMember(Long targetId, Long currentAdminId) {
        if (targetId.equals(currentAdminId)) {
            throw new IllegalArgumentException("현재 로그인 중인 관리자 본인은 삭제할 수 없습니다.");
        }

        MemberEntity member = memberRepository.findById(targetId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다. id=" + targetId));

        if (member.getRole() == RoleType.ADMIN) {
            throw new IllegalArgumentException("관리자 계정은 삭제할 수 없습니다.");
        }

        memberRepository.delete(member);
    }
}