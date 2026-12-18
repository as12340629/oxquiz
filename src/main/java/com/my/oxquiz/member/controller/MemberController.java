package com.my.oxquiz.member.controller;

import com.my.oxquiz.member.dto.MemberDto;
import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.RoleType;
import com.my.oxquiz.member.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // 회원가입 화면
    @GetMapping("/signup")
    public String signupForm() {
        return "member/signup";
    }

    // 회원가입 처리
    @PostMapping("/signup")
    public String signup(@ModelAttribute MemberDto memberDto,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        try {
            memberService.signup(memberDto);
            redirectAttributes.addFlashAttribute("message", "회원가입이 완료되었습니다. 로그인해주세요.");
            return "redirect:/member/login";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "member/signup";
        }
    }

    // 로그인 화면
    @GetMapping("/login")
    public String loginForm() {
        return "member/login";
    }

    // 로그인 처리
    @PostMapping("/login")
    public String login(@RequestParam("loginId") String loginId,
                        @RequestParam("password") String password,
                        HttpSession session,
                        Model model) {
        try {
            MemberEntity loginMember = memberService.login(loginId, password);

            // 세션 키 규칙: "loginMember"로 MemberEntity 전체 저장
            session.setAttribute("loginMember", loginMember);

            // 권한별 이동 경로 분기 (ADMIN -> 퀴즈 관리, USER -> 마이페이지)
            if (loginMember.getRole() == RoleType.ADMIN) {
                return "redirect:/admin/quiz";
            }
            return "redirect:/member/my-page";

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "member/login";
        }
    }

    // 로그아웃 처리
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // 본인 비밀번호 변경 화면 (일반 회원 / 관리자 공통)
    @GetMapping("/password")
    public String passwordForm(HttpSession session) {
        if (session.getAttribute("loginMember") == null) {
            return "redirect:/member/login";
        }
        return "member/password";
    }

    // 본인 비밀번호 변경 처리 (일반 회원 / 관리자 공통)
    @PostMapping("/password")
    public String changePassword(@RequestParam("currentPassword") String currentPassword,
                                 @RequestParam("newPassword") String newPassword,
                                 @RequestParam("confirmPassword") String confirmPassword,
                                 HttpSession session,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");
        if (loginMember == null) {
            return "redirect:/member/login";
        }

        try {
            MemberEntity updatedMember = memberService.changeMyPassword(
                    loginMember.getId(), currentPassword, newPassword, confirmPassword
            );
            // 변경된 최신 엔티티로 세션 동기화
            session.setAttribute("loginMember", updatedMember);
            redirectAttributes.addFlashAttribute("message", "비밀번호가 성공적으로 변경되었습니다.");
            return "redirect:/member/my-page";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "member/password";
        }
    }
}