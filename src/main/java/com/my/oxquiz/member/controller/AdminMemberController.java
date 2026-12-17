package com.my.oxquiz.member.controller;

import com.my.oxquiz.member.dto.MemberDto;
import com.my.oxquiz.member.service.AdminMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
        adminMemberService.approveMember(id);
        redirectAttributes.addFlashAttribute("message", "회원 승인이 완료되었습니다.");
        return "redirect:/admin/member";
    }
}