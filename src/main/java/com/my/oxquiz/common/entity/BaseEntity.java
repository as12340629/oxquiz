package com.my.oxquiz.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass // 테이블로 생성되지 않고, 상속받는 자식 엔티티에 컬럼만 물려줌
@EntityListeners(AuditingEntityListener.class) // 생성/수정 시간 자동 감지
public abstract class BaseEntity {

    @CreatedDate
    @Column(updatable = false) // 수정 시 생성일은 변경되지 않도록 고정
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}