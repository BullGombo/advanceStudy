package com.advancestudy.domain.post.controller;

import com.advancestudy.common.entity.User;
import com.advancestudy.common.utils.JWTUtil;
import com.advancestudy.data.UserFixture;
import com.advancestudy.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static com.advancestudy.data.UserFixture.DEFAULT_USERNAME;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc // Postman을 통해서 HTTP 통신을 보내는 것을 통합 테스트에서 진행함.
class PostControllerTest {

    // 우리가 지금까지 했던것처럼 Postman을 통해서 API를 호출하는 행위를 통합 테스트로 진행할 것임.

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    private String token;

    @BeforeEach
    void setUp() {
        // Filter 통과
        // JWT 토큰 유무 검사 -> 유효성 검사
        // 통합테스트에 사용할 JWT 토큰을 생성할 것.

        // JWT 토큰을 만들기 위해서는 user, role이 필요
        // user 생성 후 저장
        User user = UserFixture.createUserAdminRole();
        userRepository.save(user);
        
        // 토큰 생성
        token = jwtUtil.generateToken(user.getUsername(), user.getRoleEnum());
    }

    
    @Test
    @DisplayName("POST - /api/post = 게시글 생성 요청 성공")
    void createPost_통합테스트_성공케이스() throws Exception {

        // Given
        String requestBody =
                """
                    {
                        "content" : "통합테스트용 게시글 입니다."
                    }
                """;

        // When & Then
        mockMvc.perform(post("/api/post")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", token)
                .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value("통합테스트용 게시글 입니다."))
                .andExpect(jsonPath("$.username").value(DEFAULT_USERNAME));

    }

}