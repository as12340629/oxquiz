package com.my.oxquiz.member.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/member")
@RequiredArgsConstructor
public class AdminMemberController {

    // TODO (팀원 3): 전체 회원 목록 조회 화면 (PENDING 회원은 승인 버튼 출력)
    @GetMapping
    public String memberList(Model model) {
        return "admin/member-list";
    }

    // TODO (팀원 3): 선택한 회원의 status를 PENDING -> APPROVED로 변경 후 목록으로 리다이렉트
    @PostMapping("/{id}/approve")
    public String approveMember(@PathVariable("id") Long id) {
        return "redirect:/admin/member";
    }
}