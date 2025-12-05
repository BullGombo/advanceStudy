package com.advancestudy.common.utils;

import com.advancestudy.common.enums.UserRoleEnum;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static com.advancestudy.common.utils.JWTUtil.BEARER_PREFIX;
import static org.assertj.core.api.Assertions.assertThat;

// Mock 필요 X
class JWTUtilTest {

    // JwtUtil을 테스트 함
    private JWTUtil jwtUtil;

    private static final String SECRET_KEY = "mysecretkeyfortestcodepracticemysecretkeyfortestcodepractice";

    
    // JwtUtil 초기화
    @BeforeEach
    void setUp() {
        jwtUtil = new JWTUtil();
        ReflectionTestUtils.setField(jwtUtil, "secretKeyString", SECRET_KEY);
        jwtUtil.init();
    }

    
    // JWT 토큰 생성 메서드
    @Test
    @DisplayName("JWT 토큰 생성 시 username과 role 정보가 정상적으로 포함 여부")
    void generateToken_정상케이스() {

        // ----------------------------------------------- Given -----------------------------------------------
        String username = "Kim-Dong-Wook";
        UserRoleEnum role = UserRoleEnum.ADMIN;

        // ----------------------------------------------- When -----------------------------------------------
        String jwtToken = jwtUtil.generateToken(username, role);
        String jwt = jwtToken.substring(BEARER_PREFIX.length()); // "Bearer " 문자 제외, 순수 토큰값

        // ----------------------------------------------- Then -----------------------------------------------
        // ### 1단계 : jwtToken 문자열 시작이 "Bearer "로 시작하는지 검증
        assertThat(jwtToken).startsWith(BEARER_PREFIX);

        // ### 2단계 : jwt 가 유효한지 검증
        //Claims claims = jwtUtil.getParser().parser.parseSignedClaims(jwt).getPayload();

        // Test 코드는 언제나 서브이며, Main을 도와주는 보조 역할. 따라서 테스트코드 작성을 위해 본래 코드에 @Getter을 붙이는등의 작업은 피해야함
        JwtParser parser = (JwtParser) ReflectionTestUtils.getField(jwtUtil, "parser");

        Assertions.assertNotNull(parser);
        Claims claims = parser.parseSignedClaims(jwt).getPayload();

        // ### 3단계 : JWT 토큰 검증 로직 테스트
        assertThat(claims.get("username", String.class)).isEqualTo(username);
        assertThat(claims.get("auth", String.class)).isEqualTo(role.name());

    }
    
    
    @Test
    @DisplayName("유효한 토큰은 토큰인지 아닌지 검사, 유효하면 true 반환 - 성공 케이스")
    void validateToken_성공케이스() {
        // 유효한 토큰이 들어온 경우, 그 토큰이 유효한지 아닌지 검사
        
        // Given
        String username = "Kim-Dong-Wook";
        UserRoleEnum role = UserRoleEnum.ADMIN;

        String token = jwtUtil.generateToken(username, role)
                .substring(BEARER_PREFIX.length());

        // When
        boolean result = jwtUtil.validateToken(token);

        // Then
        assertThat(result).isTrue();

    }
    
    
    @Test
    @DisplayName("유효한 토큰인지 아닌지 검사, 유효하면 true 반환 - 실패 케이스_잘못된 jwt 토큰 제공")
    void validateToken_실패케이스_01() {

        // Given
        String token = "thisiswrongtoken";

        // When
        boolean result = jwtUtil.validateToken(token);

        // Then
        assertThat(result).isFalse();

    }


}