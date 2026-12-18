package com.my.oxquiz.member.controller;

import com.my.oxquiz.member.dto.MemberDto;
import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.service.AdminMemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/member")
@RequiredArgsConstructor
public class AdminMemberController {

    private final AdminMemberService adminMemberService;

    // 1. 전체 회원 목록 화면 조회
    @GetMapping
    public String memberList(Model model) {
        List<MemberDto> memberList = adminMemberService.findAllMembers();
        model.addAttribute("memberList", memberList);
        return "admin/member-list";
    }

    // 2. 회원 승인 처리 (PENDING -> APPROVED)
    @PostMapping("/{id}/approve")
    public String approveMember(@PathVariable("id") Long id,
                                RedirectAttributes redirectAttributes) {
        try {
            adminMemberService.approveMember(id);
            redirectAttributes.addFlashAttribute("message", "회원 승인이 완료되었습니다.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/member";
    }

    // 3. 회원 비밀번호 변경 화면 이동
    @GetMapping("/{id}/password")
    public String editPasswordForm(@PathVariable("id") Long id,
                                   HttpSession session,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");
        // 관리자 본인 계정이라면 현재 비밀번호 검증이 포함된 본인 변경 화면으로 이동
        if (loginMember != null && loginMember.getId().equals(id)) {
            return "redirect:/member/password";
        }

        try {
            MemberDto member = adminMemberService.findMemberById(id);
            model.addAttribute("member", member);
            return "admin/member-password";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/member";
        }
    }

    // 4. 회원 비밀번호 변경 처리
    @PostMapping("/{id}/password")
    public String updateMemberPassword(@PathVariable("id") Long id,
                                       @RequestParam("newPassword") String newPassword,
                                       @RequestParam("confirmPassword") String confirmPassword,
                                       Model model,
                                       RedirectAttributes redirectAttributes) {
        try {
            adminMemberService.updateMemberPassword(id, newPassword, confirmPassword);
            redirectAttributes.addFlashAttribute("message", "회원의 비밀번호가 변경되었습니다.");
            return "redirect:/admin/member";
        } catch (IllegalArgumentException e) {
            try {
                model.addAttribute("member", adminMemberService.findMemberById(id));
                model.addAttribute("error", e.getMessage());
                return "admin/member-password";
            } catch (IllegalArgumentException notFound) {
                redirectAttributes.addFlashAttribute("error", notFound.getMessage());
                return "redirect:/admin/member";
            }
        }
    }

    // 5. 회원 삭제 처리
    @PostMapping("/{id}/delete")
    public String deleteMember(@PathVariable("id") Long id,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");

        try {
            adminMemberService.deleteMember(id, loginMember.getId());
            redirectAttributes.addFlashAttribute("message", "회원이 삭제되었습니다.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/member";
    }
}