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

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizPlayController {

    private static final String SOLVED_QUIZ_IDS_KEY = "solvedQuizIds";

    private final QuizPlayService quizPlayService;

    // 랜덤 퀴즈 1건 조회 -> 남은 문제가 없으면 안내 문구 출력 후 세션 풀이 기록 초기화
    @GetMapping("/play")
    public String play(HttpSession session, Model model) {
        // 1. 세션에서 이미 푼 퀴즈 ID 목록 조회
        @SuppressWarnings("unchecked")
        Set<Long> solvedQuizIds = (Set<Long>) session.getAttribute(SOLVED_QUIZ_IDS_KEY);

        // 2. 이미 푼 문제를 제외한 랜덤 퀴즈 가져오기
        QuizDto quiz = quizPlayService.findRandomQuiz(solvedQuizIds);

        // 3. 남은 퀴즈가 없으면 메시지 출력 + 다음 요청(새로고침)부터 다시 풀 수 있도록 기록 초기화
        if (quiz == null) {
            model.addAttribute("message", "등록된 문제가 없습니다.");
            session.removeAttribute(SOLVED_QUIZ_IDS_KEY);
        } else {
            model.addAttribute("quiz", quiz);
        }
        return "quiz/play";
    }

    // 정답 체크 + 로그인 회원의 answerTrue / answerFalse +1 저장 + 푼 문제 기록 -> 결과 화면 이동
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

        // 4. 현재 세션에 푼 퀴즈 ID 기록 (중복 출제 방지)
        @SuppressWarnings("unchecked")
        Set<Long> solvedQuizIds = (Set<Long>) session.getAttribute(SOLVED_QUIZ_IDS_KEY);
        if (solvedQuizIds == null) {
            solvedQuizIds = new HashSet<>();
        }
        solvedQuizIds.add(quizId);
        session.setAttribute(SOLVED_QUIZ_IDS_KEY, solvedQuizIds);

        // 5. 결과를 화면에 보내기
        model.addAttribute("correct", correct);
        model.addAttribute("quiz", quiz);
        return "quiz/result";
    }
}