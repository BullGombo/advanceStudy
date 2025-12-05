package com.advancestudy.domain.user.controller;

import com.advancestudy.common.utils.JWTUtil;
import com.advancestudy.domain.user.model.dto.UserDto;
import com.advancestudy.domain.user.model.request.UpdateUserEmailRequest;
import com.advancestudy.domain.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor  // 생성자 자동 생성 (Lombok 라이브러리)
@RequestMapping("api/user")
@Slf4j  // 로그
public class UserController {

    private final JWTUtil jwtUtil;
    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get") // Spring Security로 Filter에서 User객체에 담은 정보에 접근 시 @AuthenticationPrincipal를 씀
    public String getUserInfo(@AuthenticationPrincipal User user) {
//        String username = (String) request.getAttribute("username");
//        log.info(username);
        log.info(user.getUsername());
        return user.getUsername();
    }

    // Spring Security를 사용하지 않는 구버전 방식
//    @PostMapping("/login")
//    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
//        String token = jwtUtil.generateToken(request.getUsername());
//        return ResponseEntity.ok(new LoginResponse(token));
//    }

    @GetMapping("/validate")
    public ResponseEntity<Boolean> checkValidate(HttpServletRequest request) { // HttpServletRequest -> Postman기준, Header의 윗쪽 정보를 받아옴
        String authorizationHeader = request.getHeader("Authorization"); // Postman기준, Header의 "Authorization"을 받아옴
        String jwt = authorizationHeader.substring(7); // "Bearer " 공백포함 7글자를 날려야 진짜 토큰값이므로.
        Boolean validate = jwtUtil.validateToken(jwt); // 토큰 유효성 검증 로직 호출
        return ResponseEntity.ok(validate);
    }

    @GetMapping("/username")
    public ResponseEntity<String> getUsername(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization"); 
        String jwt = authorizationHeader.substring(7); 
        String username = jwtUtil.extractUsername(jwt); // jwtUtil.extractUsername() -> username 추출
        return ResponseEntity.ok(username);
    }

    @PutMapping("/{username}/email")
    public ResponseEntity<String> updateEmail(@PathVariable String username, @RequestBody UpdateUserEmailRequest request) {
        log.info(" --- 3번째 : Controller : interceptor 통과 후, Service레이어 메서드 호출");
        userService.updateUserEmail(username, request.getEmail());
        log.info(" ------- 7번째 : Controller : Service레이어 메서드 수행 완료 시점");
        return ResponseEntity.ok("email updated");
    }
    
    // 이메일을 수정하는 것은 본인만 가능해야함 - 인터셉터 활용
    
    
    // JPQL CRUD 실습
    // 1. 조회
    // 2. 수정
    // 3. 삭제

    @GetMapping("/{username}/jpql")
    public ResponseEntity<UserDto> getUserByUsernameWithJpql(@PathVariable String username) {
        return ResponseEntity.ok(userService.getUserByUsername(username));
    }

    @PutMapping("/{username}/email/jpql")
    public ResponseEntity<UserDto> updateEmailByJpql(@PathVariable String username, @RequestBody UpdateUserEmailRequest request) {
        userService.updateUserEmailByJpql(username, request.getEmail());
        return ResponseEntity.ok(userService.updateUserEmailByJpql(username, request.getEmail()));
    }

    @DeleteMapping("/{username}/jpql")
    public ResponseEntity<String> deleteUserByJpql(@PathVariable String username) {
        userService.deleteUserByJpql(username);
        return ResponseEntity.ok("삭제 완료");
    }

}
