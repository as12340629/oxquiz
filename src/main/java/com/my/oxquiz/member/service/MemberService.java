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

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

//    /**
//     * 회원가입: 아이디 중복 체크 후 암호화하여 USER / PENDING 상태로 저장
//     */
    @Transactional
    public void signup(MemberDto dto) {
        if (dto.getLoginId() == null || dto.getLoginId().isBlank()) {
            throw new IllegalArgumentException("아이디를 입력해주세요.");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new IllegalArgumentException("비밀번호를 입력해주세요.");
        }
        if (memberRepository.existsByLoginId(dto.getLoginId())) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }

        MemberEntity member = new MemberEntity();
        member.setLoginId(dto.getLoginId());
        member.setPassword(passwordEncoder.encode(dto.getPassword()));
        member.setRole(RoleType.USER);
        member.setStatus(MemberStatus.PENDING);
        member.setAnswerTrue(0);
        member.setAnswerFalse(0);

        memberRepository.save(member);
    }

//    /**
//     * 로그인 검증: PENDING / APPROVED / ADMIN 모두 로그인 허용 (퀴즈 접근만 인터셉터가 제어)
//     */
    public MemberEntity login(String loginId, String password) {
        MemberEntity member = memberRepository.findByLoginId(loginId)
                .orElseThrow(() -> new IllegalArgumentException("아이디 또는 비밀번호가 일치하지 않습니다."));

        if (!passwordEncoder.matches(password, member.getPassword())) {
            throw new IllegalArgumentException("아이디 또는 비밀번호가 일치하지 않습니다.");
        }

        return member;
    }
}