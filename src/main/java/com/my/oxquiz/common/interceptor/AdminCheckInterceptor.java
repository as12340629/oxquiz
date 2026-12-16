package com.my.oxquiz.common.interceptor;

import com.my.oxquiz.member.entity.MemberEntity;
import com.my.oxquiz.member.entity.RoleType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class AdminCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loginMember") == null) {
            response.sendRedirect("/member/login");
            return false;
        }

        MemberEntity loginMember = (MemberEntity) session.getAttribute("loginMember");

        // ROLE이 ADMIN이 아니면 메인 페이지로 리다이렉트
        if (loginMember.getRole() != RoleType.ADMIN) {
            response.sendRedirect("/");
            return false;
        }

        return true;
    }
}