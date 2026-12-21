package com.my.oxquiz.quiz.repository;

import com.my.oxquiz.quiz.entity.QuizEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<QuizEntity, Long> {

    // MySQL의 RAND() 함수를 사용해 퀴즈 1건을 무작위로 조회 (퀴즈 플레이용)
    @Query(value = "SELECT * FROM quiz ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Optional<QuizEntity> findRandomQuiz();

    // 이미 푼 퀴즈 ID 목록을 제외하고 남은 퀴즈 중 1건을 무작위로 조회
    @Query(value = "SELECT * FROM quiz WHERE id NOT IN (:solvedIds) ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Optional<QuizEntity> findRandomQuizExcludingIds(@Param("solvedIds") Collection<Long> solvedIds);
}