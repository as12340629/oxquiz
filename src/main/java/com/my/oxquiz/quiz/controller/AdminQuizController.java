package com.my.oxquiz.quiz.controller;

import com.my.oxquiz.quiz.dto.QuizDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.my.oxquiz.quiz.service.AdminQuizService;


@Controller
@RequestMapping("/admin/quiz")
@RequiredArgsConstructor

public class AdminQuizController {
    private final AdminQuizService adminQuizService;

    // TODO (팀원 2): 전체 퀴즈 목록 조회 및 등록 폼 화면
    @GetMapping
    public String quizList(Model model) {

        var quizList = adminQuizService.getQuizList();
        model.addAttribute("quizList", quizList);
        return "admin/quiz-list";
    }
    // TODO (팀원 2): 신규 퀴즈 저장 후 목록으로 리다이렉트
    @PostMapping("/insert")
    public String insertQuiz(@ModelAttribute QuizDto quizDto) {
        adminQuizService.insertQuiz(quizDto);
        return "redirect:/admin/quiz";
    }

    // TODO (팀원 2): 수정할 퀴즈 1건 조회 후 수정 폼 화면 이동
    @GetMapping("/{id}")
    public String updateForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("quiz", adminQuizService.getQuizById(id));
        return "admin/quiz-update";
    }

    // TODO (팀원 2): 퀴즈 수정 처리 후 목록으로 리다이렉트
    @PostMapping("/update")
    public String updateQuiz(@ModelAttribute QuizDto quizDto) {
        adminQuizService.updateQuiz(quizDto);
        return "redirect:/admin/quiz";
    }

    // TODO (팀원 2): 퀴즈 삭제 처리 후 목록으로 리다이렉트
    @PostMapping("/delete")
    public String deleteQuiz(@RequestParam("id") Long id) {
        adminQuizService.deleteQuiz(id);
        return "redirect:/admin/quiz";
    }
}