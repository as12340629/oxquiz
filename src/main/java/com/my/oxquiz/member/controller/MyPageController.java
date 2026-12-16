package com.my.oxquiz.member.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MyPageController {

    // TODO (팀원 1): 세션의 loginMember ID로 DB에서 최신 회원 정보를 다시 조회해 model에 담아 반환
    // (점수 변동 및 관리자의 승인 상태 변경을 실시간 반영하기 위해 DB 재조회 권장)
    @GetMapping("/member/my-page")
    public String myPage(HttpSession session, Model model) {
        return "member/my-page";
    }
}