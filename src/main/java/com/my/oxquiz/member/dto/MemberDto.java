package com.my.oxquiz.member.dto;

import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.MemberStatus;
import com.my.oxquiz.member.entity.RoleType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberDto {

    private Long id;
    private String loginId;
    private String password;
    private RoleType role;
    private MemberStatus status;
    private Integer answerTrue;
    private Integer answerFalse;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Entity -> DTO 변환 (프로젝트 규칙: 메서드명 toDto 통일)
    public static MemberDto toDto(MemberEntity entity) {
        MemberDto dto = new MemberDto();
        dto.setId(entity.getId());
        dto.setLoginId(entity.getLoginId());
        dto.setRole(entity.getRole());
        dto.setStatus(entity.getStatus());
        dto.setAnswerTrue(entity.getAnswerTrue());
        dto.setAnswerFalse(entity.getAnswerFalse());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}