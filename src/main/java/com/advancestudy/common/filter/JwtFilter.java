package com.advancestudy.common.filter;

import com.advancestudy.common.enums.UserRoleEnum;
import com.advancestudy.common.utils.JWTUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
@Order(3)
public class JwtFilter extends OncePerRequestFilter {
    private final JWTUtil jWTUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 토큰을 발급받는 로그인의 경우, 아직 토큰이 없기 때문에 -> 토큰 검사를 하지 않아도 통과
        String requestURI = request.getRequestURI();
        if(requestURI.equals("/api/login")) {
            filterChain.doFilter(request, response);
            return;
        }


        // 토큰 존재 유무 검사
        String authorizationHeader = request.getHeader("Authorization"); // Postman기준, Header의 "Authorization"을 받아옴
        if(authorizationHeader == null || authorizationHeader.isBlank()) {
            log.info("Authorization header is empty, JWT토큰이 필요합니다.");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT토큰이 필요합니다.");
            return;
        }


        // 토큰이 있을 시, 유효성 검사
        String jwt = authorizationHeader.substring(7); // "Bearer " 공백포함 7글자를 날려야 진짜 토큰값이므로.
        if(!jWTUtil.validateToken(jwt)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("{\"error\": \"Unauthorized\"}");
        }


        // 토큰이 유효할 시, 정보 추출
        String username = jWTUtil.extractUsername(jwt);
        String auth = jWTUtil.extractRole(jwt);
        
        // String타입으로 추출한 auth를 다시 UserRoleEnum타입으로 변환
        UserRoleEnum userRoleEnum = UserRoleEnum.valueOf(auth);


        // JWT에서 복호화 한 데이터 저장하기

        // Servlet이 들고있는 request에는 Postman의 윗쪽 정보(Headers)말고도 attribute라는 Map타입 저장공간이 존재
        // attribute에 "username"-username 이라는 key-value값을 저장하여 필터를 통과
        //request.setAttribute("username", username); -> Spring Security 방식에 맞는 방법으로 만들어 줄 것

        // Spring Security 에서 제공하는 User객체를 생성 (ctrl+b로 확인)
        User user = new User(username, "", List.of(userRoleEnum::getRole));
        // SecurityContextHolder(Authentication)에 정보 저장
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));

        log.info(" - 1번째 : JWTFilter : 인증/인가 성공 -> interceptor");

        filterChain.doFilter(request, response);
        
        log.info(" -------- 8번째 : JWTFilter : Controller로부터 받은 반환값 -> Postman에 전달");

    }
}
