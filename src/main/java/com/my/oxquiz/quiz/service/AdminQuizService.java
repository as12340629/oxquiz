package com.my.oxquiz.quiz.service;

import com.my.oxquiz.quiz.dto.QuizDto;
import com.my.oxquiz.quiz.entity.QuizEntity;
import com.my.oxquiz.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminQuizService {

    private final QuizRepository quizRepository;

    // QuizRepository 객체를 전달받아 필드에 저장
    public AdminQuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    // 전체 퀴즈 목록 조회
    public List<QuizDto> getQuizList() {
        return quizRepository.findAll()
                .stream()
                .map(QuizDto::toDto)
                .toList();
    }

    // 신규 퀴즈 등록
    public void insertQuiz(QuizDto quizDto) {
        quizRepository.save(quizDto.toEntity());
    }

    // 퀴즈 삭제
    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    // 수정할 퀴즈 (1건) 꺼내오기
    public QuizDto getQuizById(Long id) {
        return quizRepository.findById(id)
                .map(QuizDto::toDto)
                .orElse(null);
    }

    // 퀴즈 내용 수정해서 저장하기
    @Transactional
    public void updateQuiz(QuizDto quizDto) {
        QuizEntity quiz = quizRepository.findById(quizDto.getId()).orElse(null);
        if (quiz != null) {
            quiz.setContent(quizDto.getContent());
            quiz.setAnswer(quizDto.getAnswer());
            quiz.setWriter(quizDto.getWriter());
        }
    }
}