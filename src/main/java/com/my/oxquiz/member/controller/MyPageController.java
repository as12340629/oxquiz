package com.my.oxquiz.member.controller;

import com.my.oxquiz.member.dto.MemberDto;
import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.repository.MemberRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MyPageController {

    private final MemberRepository memberRepository;

    @GetMapping("/member/my-page")
    public String myPage(HttpSession session, Model model) {
        // 1. 세션에서 로그인한 회원 정보 꺼내기
        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");
        if (loginMember == null) return "redirect:/member/login";

        // 2. id로 DB에서 최신 회원 정보 다시 조회 (관리자에 의해 삭제된 계정이면 세션 무효화)
        MemberEntity member = memberRepository.findById(loginMember.getId()).orElse(null);
        if (member == null) {
            session.invalidate();
            return "redirect:/member/login";
        }

        // 3. 세션 갱신
        session.setAttribute("loginMember", member);

        // 4. 정답률 계산 (푼 문제가 없으면 0)
        double correctRate = 0;
        int total = member.getAnswerTrue() + member.getAnswerFalse();
        if (total > 0) {
            correctRate = member.getAnswerTrue() * 100.0 / total;
        }

        // 5. DTO로 변환해서 화면에 보내기
        model.addAttribute("member", MemberDto.toDto(member));
        model.addAttribute("correctRate", correctRate);

        return "member/my-page";
    }
}