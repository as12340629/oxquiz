package com.my.oxquiz.common.init;

import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.MemberStatus;
import com.my.oxquiz.member.entity.RoleType;
import com.my.oxquiz.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // root 계정이 DB에 없을 때만 최초 1회 삽입 (재기동 시 UNIQUE 제약조건 오류 방지)
        if (!memberRepository.existsByLoginId("admin")) {
            MemberEntity admin = new MemberEntity();
            admin.setLoginId("admin");
            admin.setPassword(passwordEncoder.encode("1111"));
            admin.setRole(RoleType.ADMIN);
            admin.setStatus(MemberStatus.APPROVED); // 관리자도 퀴즈 플레이가 가능하도록 APPROVED 설정
            admin.setAnswerTrue(0);
            admin.setAnswerFalse(0);

            memberRepository.save(admin);
        }
    }
}