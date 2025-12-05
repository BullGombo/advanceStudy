package com.advancestudy.domain.post.service;

import com.advancestudy.common.entity.Post;
import com.advancestudy.common.entity.User;
import com.advancestudy.data.PostFixture;
import com.advancestudy.data.UserFixture;
import com.advancestudy.domain.post.model.dto.PostDto;
import com.advancestudy.domain.post.repository.PostRepository;
import com.advancestudy.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class PostServiceIntegrationTest {

    @Autowired
    private PostService postService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    
    @Test
    @DisplayName("게시글 생성 통합 테스트 - 실제 DB에 저장 및 조회 검증")
    void createPost_통합테스트_성공케이스() {

        // Given
        User user = UserFixture.createUserAdminRole();
        userRepository.save(user);

        // When
        PostDto result = postService.createPost(user.getUsername(), "테스트용 게시글 내용입니다.");

        // Then
        List<Post> savedPostList = postRepository.findAll();

        assertThat(savedPostList).hasSize(6);

        // 실제 db의 0번째 게시글의 작성자명 <-> UserFixture의 유저명(지금 넣은) - 비교
        assertThat(savedPostList.get(0).getUser().getUsername()).isEqualTo(user.getUsername());
        assertThat(savedPostList.get(0).getContent()).isEqualTo("테스트용 게시글 내용입니다.");
        
        // 서버가 구동하면서 initData 클래스가 실행됨
        // 따라서 InitData를 주석처리하고 실행해야함

    }

}