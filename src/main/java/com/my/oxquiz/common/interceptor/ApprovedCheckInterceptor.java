package com.my.oxquiz.common.interceptor;

import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.MemberStatus;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class ApprovedCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loginMember") == null) {
            response.sendRedirect("/member/login");
            return false;
        }

        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");

        // PENDING(미승인) 상태인 경우 퀴즈 플레이 차단 후 마이페이지로 이동
        if (loginMember.getStatus() != MemberStatus.APPROVED) {
            response.sendRedirect("/member/my-page");
            return false;
        }

        return true;
    }
}