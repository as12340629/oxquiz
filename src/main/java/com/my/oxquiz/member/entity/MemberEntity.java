package com.my.oxquiz.member.entity;

import com.my.oxquiz.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

// DB Table <-> Class가 1:1로 매핑
@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "member")
public class MemberEntity extends BaseEntity {

    // PK 지정 (자동 증가)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // mysql -> bigint

    // 로그인 아이디 (중복 불가, 필수)
    @Column(unique = true, nullable = false)
    private String loginId;

    // 암호화된 비밀번호 (필수)
    @Column(nullable = false)
    private String password;

    // 권한 (ADMIN 또는 USER, 문자열로 DB 저장)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleType role;

    // 승인 상태 (PENDING 또는 APPROVED, 문자열로 DB 저장)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberStatus status;

    // 맞은 수 (NullPointerException 방지를 위해 Java 필드에서 0으로 초기화)
    @Column(nullable = false)
    private Integer answerTrue = 0;

    // 틀린 수 (Java 필드에서 0으로 초기화)
    @Column(nullable = false)
    private Integer answerFalse = 0;
}