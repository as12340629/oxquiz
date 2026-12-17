package com.my.oxquiz.common.config;

import com.my.oxquiz.common.interceptor.AdminCheckInterceptor;
import com.my.oxquiz.common.interceptor.ApprovedCheckInterceptor;
import com.my.oxquiz.common.interceptor.LoginCheckInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 1. 설정 파일 선언
public class WebMvcConfig implements WebMvcConfigurer {
    // 2. 스프링 MVC 설정을 바꿀 수 있는 리모컨(인터페이스) 장착
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 3. 인터셉터 등록 메서드 오버라이딩
        // 4. 1순위: 로그인 여부 체크 (메인, 로그인, 회원가입, 정적 리소스 제외 전체 적용)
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

        // 5. 2순위: 관리자 권한 체크 (/admin/** 경로는 ADMIN만 접근 가능)
        registry.addInterceptor(new AdminCheckInterceptor())
                .order(2)
                .addPathPatterns("/admin/**");

        // 6. 3순위: 승인 회원 체크 (/quiz/** 경로는 APPROVED 상태만 접근 가능)
        registry.addInterceptor(new ApprovedCheckInterceptor())
                .order(3)
                .addPathPatterns("/quiz/**");
    }
    // 노션 문서의 URL 표에는 관리자 퀴즈 CRUD가 /quiz로,
    // 사용자 퀴즈 플레이가 /quiz/play, /quiz/check로 되어 있어
    //AdminCheckInterceptor와 ApprovedCheckInterceptor의 경로가 겹칠 위험

}