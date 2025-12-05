package com.advancestudy.common.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(2) // <-- 필터 체인 순서 지정
public class KDWFilter2 extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 요청이 들어올 때 실행되는 부분
        System.out.println("## KDWFilter2 진입");

        // 필터 체인 진행 (필터 체인 등록)
        filterChain.doFilter(request,response);

        // 요청이 나갈 때 실행되는 부분
        System.out.println("## KDWFilter2 나감");

    }

}
