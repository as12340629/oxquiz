package com.my.oxquiz.quiz.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizPlayController {

    // TODO (팀원 1): 랜덤 퀴즈 1건 조회 -> 없으면 '등록된 문제가 없습니다.' 메시지 전달
    @GetMapping("/play")
    public String play(Model model) {
        return "quiz/play";
    }

    // TODO (팀원 1): 정답 체크 + 로그인 회원의 answerTrue / answerFalse +1 저장 -> 결과 화면 이동
    @PostMapping("/check")
    public String check(@RequestParam("quizId") Long quizId,
                        @RequestParam("userAnswer") Boolean userAnswer,
                        HttpSession session,
                        Model model) {
        return "quiz/result";
    }
}