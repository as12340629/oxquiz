package com.my.oxquiz.member.repository;

import com.my.oxquiz.member.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {

    // 1. 로그인 아이디 중복 여부 확인 (초기 관리자 생성 및 회원가입 중복 체크용)
    // 실행 SQL: SELECT COUNT(*) > 0 FROM member WHERE login_id = ?
    boolean existsByLoginId(String loginId);

    // 2. 로그인 아이디로 회원 단건 조회 (로그인 검증용)
    // 실행 SQL: SELECT * FROM member WHERE login_id = ?
    Optional<MemberEntity> findByLoginId(String loginId);
}