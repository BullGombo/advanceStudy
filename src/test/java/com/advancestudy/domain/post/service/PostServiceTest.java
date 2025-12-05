package com.advancestudy.domain.post.service;

import com.advancestudy.common.entity.Post;
import com.advancestudy.common.entity.User;
import com.advancestudy.common.enums.UserRoleEnum;
import com.advancestudy.data.PostFixture;
import com.advancestudy.data.UserFixture;
import com.advancestudy.domain.post.model.dto.PostDto;
import com.advancestudy.domain.post.repository.PostRepository;
import com.advancestudy.domain.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;

import static com.advancestudy.data.UserFixture.DEFAULT_USERNAME;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// 의존성이 높은 클래스의 의존성 제거
@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private  PostService postService;

    private User testUser;

    // 각 테스트 실행 전 세팅
    // 단점 : 불필요할 시에도 실행됨...
    // 따라서, Fixture를 쓰는게 합리적
    @BeforeEach
    void setUp() {
        testUser = UserFixture.createUserAdminRole();
    }


    // 게시글 생성 단위 테스트
    @Test
    @DisplayName("게시글 생성 성공 - 유효한 사용자와 내용 -> 성공케이스")
    void createPost_success() {

        // Given

        // 가짜 객체
        //User testUser = UserFixture.createUserAdminRole();
        Post testPost = PostFixture.createPost1();

        // 메인코드 수정없이, 객체의 값 임의 조작 - id 값 부여 ( null X )
        //ReflectionTestUtils.setField(testPost, "id", 1L);

        // 가짜 레포지토리 접근 시, 가짜 객체를 반환하도록 정의
        when(userRepository.findByUsername(testUser.getUsername())).thenReturn(Optional.of(testUser));
        when(postRepository.save(any(Post.class))).thenReturn(testPost);

        // When
        PostDto result = postService.createPost(testUser.getUsername(), testPost.getContent());

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getContent()).isEqualTo(testPost.getContent());
        assertThat(result.getId()).isEqualTo(testPost.getId());
        assertThat(result.getUserName()).isEqualTo(DEFAULT_USERNAME);

        // PostRepository가 한번만 호출되었는지, 그리고 그것이 save 동작인지를 체크
        verify(postRepository, times(1)).save(any(Post.class));

    }


    @Test
    @DisplayName("사용자명 기준으로 게시글 목록 조회 - 성공")
    void getPostListByUsername_success() {

        // Given
//        String username = "Kim-Dong-Wook";
//        User testUser = UserFixture.createUserAdminRole();

        List<Post> postList = List.of(
            PostFixture.createPost1(),
            PostFixture.createPost2()
        );

        testUser.getPosts().addAll(postList);

        when(userRepository.findByUsername(DEFAULT_USERNAME)).thenReturn(Optional.of(testUser));

        // When
        List<PostDto> result = postService.getPostListByUsername(DEFAULT_USERNAME);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(2);
        assertThat(result.get(0).getUserName()).isEqualTo(DEFAULT_USERNAME);
        assertThat(result.get(1).getUserName()).isEqualTo(DEFAULT_USERNAME);
        assertThat(result.get(0).getContent()).isEqualTo("content1");
        assertThat(result.get(1).getContent()).isEqualTo("content2");

    }
    
    @Test
    @DisplayName("사용자명 기준으로 게시글 목록 조회 - 실패1_사용자가 없는 경우")
    void getPostListByUsername_fail_case1() {

        // Given
        when(userRepository.findByUsername("Kim-Dong-Wook")).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> postService.getPostListByUsername("Kim-Dong-Wook"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("등록된 사용자가 없습니다.");

    }

}