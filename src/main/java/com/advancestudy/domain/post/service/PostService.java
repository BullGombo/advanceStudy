package com.advancestudy.domain.post.service;

import com.advancestudy.common.entity.Post;
import com.advancestudy.common.entity.User;
import com.advancestudy.domain.post.model.dto.PostDto;
import com.advancestudy.domain.post.model.dto.PostSummaryDto;
import com.advancestudy.domain.post.repository.PostRepository;
import com.advancestudy.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostDto createPost(String username, String content){

        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new IllegalArgumentException("등록된 사용자가 없습니다.")
        );

        Post post = postRepository.save(new Post(content, user));

        return PostDto.from(post);
    }

    // 디버깅 모드로 실행하여 Lazy-지연 로딩시의 쿼리를 확인 가능
    // user와 post 각각을 필요할 때에 쿼리를 쏨
    public List<PostDto> getPostListByUsername(String username){

        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new IllegalArgumentException("등록된 사용자가 없습니다.")
        );

        List<Post> postList = user.getPosts();
        
        // postList를 postDto List로 변환 후 반환
        return postList.stream()
                .map(PostDto::from)
                .collect(Collectors.toList());
    }

    public List<PostSummaryDto> getPostSummaryListByUsername(String username){
//        User user = userRepository.findByUsername(username).orElseThrow(
//                () -> new IllegalArgumentException("등록된 사용자가 없습니다.")
//        );
//        List<PostSummaryDto> result = new ArrayList<>();
//        for (Post post : user.getPosts()) {
//            int commentCount = post.getComments().size();
//            result.add(new PostSummaryDto(post.getContent(), commentCount));
//        }
//        return result;
        
//        // Join Fetch JPQL을 활용하여 N+1문제 해결
//        List<Post> postList = postRepository.findAllWithCommentsByUsername(username);
//        return postList.stream()
//                .map(post -> new PostSummaryDto(post.getContent(), post.getComments().size()))
//                .toList();

        // EntityGraph를 활용하여 N+1문제 해결
//        List<Post> postList = postRepository.findByUserUsername(username);
//        return postList.stream()
//            .map(post -> new PostSummaryDto(post.getContent(), post.getComments().size()))
//            .toList();

        // DTO Projection
        List<PostSummaryDto> result = postRepository.findAllWithCommentsByUsername(username);
        return result;

    }

}
