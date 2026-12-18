package com.my.oxquiz.quiz.controller;

import com.my.oxquiz.quiz.dto.QuizDto;
import com.my.oxquiz.quiz.service.AdminQuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@RequestMapping("/admin/quiz")
@RequiredArgsConstructor
public class AdminQuizController {

    private final AdminQuizService adminQuizService;

    // 전체 퀴즈 목록 조회 및 등록 폼 화면
    @GetMapping
    public String quizList(Model model) {
        var quizList = adminQuizService.getQuizList();
        model.addAttribute("quizList", quizList);
        model.addAttribute("quizForm", new QuizDto());
        return "admin/quiz-list";
    }

    // 신규 퀴즈 저장 (검증 실패 시 경고 문구 출력, 성공 시 목록으로 리다이렉트)
    @PostMapping("/insert")
    public String insertQuiz(@ModelAttribute QuizDto quizDto,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        Map<String, String> errors = adminQuizService.validateQuiz(quizDto);

        if (!errors.isEmpty()) {
            model.addAttribute("error", "필수 항목을 모두 입력하고 정답을 선택해주세요.");
            model.addAttribute("errors", errors);
            model.addAttribute("quizForm", quizDto);
            model.addAttribute("quizList", adminQuizService.getQuizList());
            return "admin/quiz-list";
        }

        adminQuizService.insertQuiz(quizDto);
        redirectAttributes.addFlashAttribute("message", "퀴즈가 등록되었습니다.");
        return "redirect:/admin/quiz";
    }

    // 수정할 퀴즈 1건 조회 후 수정 폼 화면 이동
    @GetMapping("/{id}")
    public String updateForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("quiz", adminQuizService.getQuizById(id));
        return "admin/quiz-update";
    }

    // 퀴즈 수정 처리 후 목록으로 리다이렉트
    @PostMapping("/update")
    public String updateQuiz(@ModelAttribute QuizDto quizDto) {
        adminQuizService.updateQuiz(quizDto);
        return "redirect:/admin/quiz";
    }

    // 퀴즈 삭제 처리 후 목록으로 리다이렉트
    @PostMapping("/delete")
    public String deleteQuiz(@RequestParam("id") Long id) {
        adminQuizService.deleteQuiz(id);
        return "redirect:/admin/quiz";
    }
}