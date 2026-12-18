package com.my.oxquiz.quiz.service;

import com.my.oxquiz.quiz.dto.QuizDto;
import com.my.oxquiz.quiz.entity.QuizEntity;
import com.my.oxquiz.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    // 퀴즈 입력값 검증 (문제, 정답, 작성자 필수 체크 및 공백만 입력 방지)
    public Map<String, String> validateQuiz(QuizDto quizDto) {
        Map<String, String> errors = new LinkedHashMap<>();

        if (quizDto.getContent() == null || quizDto.getContent().isBlank()) {
            errors.put("content", "문제를 입력해주세요.");
        }
        if (quizDto.getAnswer() == null) {
            errors.put("answer", "정답(O 또는 X)을 선택해주세요.");
        }
        if (quizDto.getWriter() == null || quizDto.getWriter().isBlank()) {
            errors.put("writer", "작성자를 입력해주세요.");
        }

        return errors;
    }

    // 신규 퀴즈 등록
    @Transactional
    public void insertQuiz(QuizDto quizDto) {
        Map<String, String> errors = validateQuiz(quizDto);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join(" ", errors.values()));
        }

        quizDto.setContent(quizDto.getContent().trim());
        quizDto.setWriter(quizDto.getWriter().trim());
        quizRepository.save(quizDto.toEntity());
    }

    // 퀴즈 삭제
    @Transactional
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