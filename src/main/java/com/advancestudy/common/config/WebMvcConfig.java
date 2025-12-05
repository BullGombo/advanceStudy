package com.advancestudy.common.config;

import com.advancestudy.common.interceptor.UserOwnerCheckInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final UserOwnerCheckInterceptor userOwnerCheckInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(userOwnerCheckInterceptor)
                .addPathPatterns("/api/user/**/email"); // UserController의 email수정 메서드에서만 userOwnerCheckInterceptor인터셉터가 동작
    }

}
