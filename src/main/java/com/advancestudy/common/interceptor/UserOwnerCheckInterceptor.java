package com.advancestudy.common.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class UserOwnerCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {

        // 1. 현재 로그인한 사용자 이름 추출
        // -> JWTFilter를 거칠때 넣는 SecurityContextHolder 에서 사용자 정보를 꺼내서 Authentication으로 저장
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = auth.getName(); // 현재 로그인한 사용자명


        // 2. 요청한 URL -> /api/user/{username}/email 에서 username 추출
        String path = request.getRequestURI();
        String decodedPath = URLDecoder.decode(path, StandardCharsets.UTF_8);

        String[] parts = decodedPath.split("/");
        //String userName = parts[1];
        String username = parts[parts.length - 2];


        // 3. 로그인한 사용자 <-> 이메일 변경을 하려는 사용자 : 일치 검증

        // 3-1. 불일치 시 -> Controller 접근 불허
        if(!currentUserName.equals(username)) {
            log.info("잘못된 접근입니다.");
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "본인만 수정할 수 있습니다.");
            return false;
        }

        log.info(" -- 2번째 : interceptor : Controller로 들어가기 전, 마지막 권한 검사 실행");

        // 3-2. 일치 시 -> Controller 접근 허용
        return true;

    }

}
