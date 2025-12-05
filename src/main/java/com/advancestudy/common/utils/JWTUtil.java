package com.advancestudy.common.utils;

import com.advancestudy.common.enums.UserRoleEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

import java.util.Date;


@Slf4j(topic = "JwtUtil")
@Component
//@Getter
public class JWTUtil {

    public static final String BEARER_PREFIX = "Bearer "; // Postman-Authorization Bearer~로 시작하는 부분 프리픽스
    private static final long TOKEN_TIME = 60 * 60 * 1000L; // 토큰 만료기한 - 60분

    // import org.springframework.beans.factory.annotation.Value; -> 롬복의 Value 아님!
    @Value("${jwt.secret.key}")           // application.yml 에 있는 key 가져옴
    private String secretKeyString;

    private SecretKey key;
    private JwtParser parser;

    /**
     * 빈 초기화 메서드
     * @PostConstruct 어플리케이션 실행 시 가장 먼저 실행 되게 하는 어노테이션
     */
    
    // 서버 실행 시 가장 먼저 실행!
    // JWT 세팅
    @PostConstruct
    public void init() {
        byte[] bytes = Decoders.BASE64.decode(secretKeyString);
        this.key = Keys.hmacShaKeyFor(bytes);
        this.parser = Jwts.parser()
                .verifyWith(this.key)
                .build();
    }


    // 토큰 생성
    public String generateToken(String username, UserRoleEnum role) {
        Date now = new Date();
        return BEARER_PREFIX + Jwts.builder() // 토큰 생성
                .claim("username", username) // 넣을 값
                .claim("auth", role)
                // .claim("email", email)
                .issuedAt(now) // 발행 시점
                .expiration(new Date(now.getTime() + TOKEN_TIME)) // 발행시점으로부터의 만료시간
                .signWith(key, Jwts.SIG.HS256) // 암호화 알고리즘과 키
                .compact();
    }

    // 토큰 검증
    public boolean validateToken(String token) {
        if (token == null || token.isBlank()) return false;
        try {
            parser.parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // 개별 예외 분리 없음: 서명/형식/만료 등 모든 실패를 한 번에 처리
            log.debug("Invalid JWT: {}", e.toString());
            return false;
        }
    }



    // 토큰 복호화
    private Claims extractAllClaims(String token) {return parser.parseSignedClaims(token).getPayload();}

    public String extractUsername(String token) {
        return extractAllClaims(token).get("username", String.class);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("auth", String.class);   // auth는 권한
    }

//    public String extractEmail(String token) {
//        return extractAllClaims(token).get("email", String.class);
//    }


}