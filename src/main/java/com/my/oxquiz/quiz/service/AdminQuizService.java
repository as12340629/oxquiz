
package com.my.oxquiz.quiz.service;

import com.my.oxquiz.quiz.dto.QuizDto;
import com.my.oxquiz.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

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
}