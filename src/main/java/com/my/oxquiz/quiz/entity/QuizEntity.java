package com.my.oxquiz.quiz.entity;

import com.my.oxquiz.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

// DB Table <-> Class가 1:1로 매핑
@Entity
@Data
@EqualsAndHashCode(callSuper = false) // BaseEntity 상속 시 Lombok 경고 방지
@Table(name = "quiz")
public class QuizEntity extends BaseEntity {

    // PK 지정 (자동 증가)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // mysql -> bigint

    // 퀴즈 내용 (필수, 긴 텍스트 저장을 위해 TEXT 타입 지정)
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    // 정답 (필수, true = O, false = X)
    @Column(nullable = false)
    private Boolean answer;

    // 작성자 (필수)
    @Column(nullable = false)
    private String writer;
}