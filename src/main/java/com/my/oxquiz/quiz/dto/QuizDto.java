package com.my.oxquiz.quiz.dto;

import com.my.oxquiz.quiz.entity.QuizEntity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class QuizDto {

    private Long id;
    private String content;
    private Boolean answer;
    private String writer;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Entity -> DTO 변환
    public static QuizDto toDto(QuizEntity entity) {
        QuizDto dto = new QuizDto();
        dto.setId(entity.getId());
        dto.setContent(entity.getContent());
        dto.setAnswer(entity.getAnswer());
        dto.setWriter(entity.getWriter());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }

    // DTO -> Entity 변환 (팀원 2의 퀴즈 등록 시 편의용)
    public QuizEntity toEntity() {
        QuizEntity entity = new QuizEntity();
        entity.setId(this.id);
        entity.setContent(this.content);
        entity.setAnswer(this.answer);
        entity.setWriter(this.writer);
        return entity;
    }
}