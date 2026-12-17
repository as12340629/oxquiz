package com.my.oxquiz.quiz.controller;

import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.quiz.dto.QuizDto;
import com.my.oxquiz.quiz.service.QuizPlayService;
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

    private final QuizPlayService quizPlayService;

    // TODO (팀원 1): 랜덤 퀴즈 1건 조회 -> 없으면 '등록된 문제가 없습니다.' 메시지 전달
    @GetMapping("/play")
    public String play(Model model) {
        // 1. 랜덤 퀴즈 가져오기
        QuizDto quiz = quizPlayService.findRandomQuiz();

        // 2. 퀴즈가 없으면 메시지, 있으면 퀴즈를 화면에 보내기
        if (quiz == null) {
            model.addAttribute("message", "등록된 문제가 없습니다.");
        } else {
            model.addAttribute("quiz", quiz);
        }
        return "quiz/play";
    }

    // TODO (팀원 1): 정답 체크 + 로그인 회원의 answerTrue / answerFalse +1 저장 -> 결과 화면 이동
    @PostMapping("/check")
    public String check(@RequestParam("quizId") Long quizId,
                        @RequestParam("userAnswer") Boolean userAnswer,
                        HttpSession session,
                        Model model) {
        // 1. 세션에서 로그인한 회원 정보 꺼내기
        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");
        if (loginMember == null) return "redirect:/member/login";

        // 2. 푼 퀴즈 가져오기 (없으면 다시 문제 화면으로)
        QuizDto quiz = quizPlayService.findById(quizId);
        if (quiz == null) return "redirect:/quiz/play";

        // 3. 정답 체크 및 점수 저장
        boolean correct = quizPlayService.checkAnswer(quizId, loginMember.getId(), userAnswer);

        // 4. 결과를 화면에 보내기
        model.addAttribute("correct", correct);
        model.addAttribute("quiz", quiz);
        return "quiz/result";
    }
}