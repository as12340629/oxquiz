package com.my.oxquiz.quiz.service;

import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.repository.MemberRepository;
import com.my.oxquiz.quiz.dto.QuizDto;
import com.my.oxquiz.quiz.entity.QuizEntity;
import com.my.oxquiz.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class QuizPlayService {
    private final QuizRepository quizRepository;
    private final MemberRepository memberRepository;

    public QuizPlayService(QuizRepository quizRepository, MemberRepository memberRepository) {
        this.quizRepository = quizRepository;
        this.memberRepository = memberRepository;
    }

    // 이미 푼 퀴즈를 제외하고 랜덤 퀴즈 1개 가져오기
    public QuizDto findRandomQuiz(Set<Long> solvedQuizIds) {
        QuizEntity quiz;
        if (solvedQuizIds == null || solvedQuizIds.isEmpty()) {
            quiz = quizRepository.findRandomQuiz().orElse(null);
        } else {
            quiz = quizRepository.findRandomQuizExcludingIds(solvedQuizIds).orElse(null);
        }

        // 등록된 퀴즈가 없거나 남은 퀴즈가 없으면 null
        if (quiz == null) return null;
        return QuizDto.toDto(quiz);
    }

    // 퀴즈 번호로 퀴즈 1개 가져오기 (결과 화면에서 사용)
    public QuizDto findById(Long quizId) {
        QuizEntity quiz = quizRepository.findById(quizId).orElse(null);
        if (quiz == null) return null;
        return QuizDto.toDto(quiz);
    }

    // 정답 체크 및 점수 저장
    @Transactional
    public boolean checkAnswer(Long quizId, Long memberId, Boolean userAnswer) {
        // 1. 퀴즈와 회원을 DB에서 조회
        QuizEntity quiz = quizRepository.findById(quizId).orElse(null);
        MemberEntity member = memberRepository.findById(memberId).orElse(null);
        if (quiz == null || member == null) return false;

        // 2. 정답 비교
        boolean correct = quiz.getAnswer().equals(userAnswer);

        // 3. 맞으면 맞힌 수 +1, 틀리면 틀린 수 +1
        if (correct) {
            member.setAnswerTrue(member.getAnswerTrue() + 1);
        } else {
            member.setAnswerFalse(member.getAnswerFalse() + 1);
        }

        // 4. 저장
        memberRepository.save(member);
        return correct;
    }
}