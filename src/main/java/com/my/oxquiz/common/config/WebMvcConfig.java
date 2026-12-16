package com.my.oxquiz.common.config;

import com.my.oxquiz.common.interceptor.AdminCheckInterceptor;
import com.my.oxquiz.common.interceptor.ApprovedCheckInterceptor;
import com.my.oxquiz.common.interceptor.LoginCheckInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 1순위: 로그인 여부 체크 (메인, 로그인, 회원가입, 정적 리소스 제외 전체 적용)
        registry.addInterceptor(new LoginCheckInterceptor())
                .order(1)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/",
                        "/member/login",
                        "/member/signup",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/error"
                );

        // 2순위: 관리자 권한 체크 (/admin/** 경로는 ADMIN만 접근 가능)
        registry.addInterceptor(new AdminCheckInterceptor())
                .order(2)
                .addPathPatterns("/admin/**");

        // 3순위: 승인 회원 체크 (/quiz/** 경로는 APPROVED 상태만 접근 가능)
        registry.addInterceptor(new ApprovedCheckInterceptor())
                .order(3)
                .addPathPatterns("/quiz/**");
    }
    // 노션 문서의 URL 표에는 관리자 퀴즈 CRUD가 /quiz로,
    // 사용자 퀴즈 플레이가 /quiz/play, /quiz/check로 되어 있어
    //AdminCheckInterceptor와 ApprovedCheckInterceptor의 경로가 겹칠 위험

}