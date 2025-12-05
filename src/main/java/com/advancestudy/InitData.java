package com.advancestudy;

import com.advancestudy.common.entity.Comment;
import com.advancestudy.common.entity.Post;
import com.advancestudy.common.entity.User;
import com.advancestudy.common.enums.UserRoleEnum;
import com.advancestudy.domain.comment.repository.CommentRepository;
import com.advancestudy.domain.post.repository.PostRepository;
import com.advancestudy.domain.user.repository.UserRepository;
import com.advancestudy.domain.user.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InitData {

    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    
    @PostConstruct // 어플리케이션 실행시 가장 먼저 실행되게하는 어노테이션
    @Transactional
    public void init() {

        User user1 = new User("김동욱기본데이터", passwordEncoder.encode("1234"), "ormaju15123647@gmail.com", UserRoleEnum.ADMIN);
        User user2 = new User("홍길동", passwordEncoder.encode("1234"), "hong1700@gmail.com", UserRoleEnum.NORMAL);
        User user3 = new User("김삿갓", passwordEncoder.encode("1234"), "kimsat1700@naver.com", UserRoleEnum.NORMAL);
        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.save(user3);

        Post post1 = new Post("1번 게시글", user1);
        Post post2 = new Post("2번 게시글", user1);
        Post post3 = new Post("3번 게시글", user2);
        Post post4 = new Post("4번 게시글", user2);
        Post post5 = new Post("5번 게시글", user3);
        postRepository.save(post1);
        postRepository.save(post2);
        postRepository.save(post3);
        postRepository.save(post4);
        postRepository.save(post5);

        Comment comment1 = new Comment("1번 댓글", post1);
        Comment comment2 = new Comment("2번 댓글", post1);
        Comment comment3 = new Comment("3번 댓글", post1);
        Comment comment4 = new Comment("4번 댓글", post2);
        Comment comment5 = new Comment("5번 댓글", post2);
        Comment comment6 = new Comment("6번 댓글", post3);
        Comment comment7 = new Comment("7번 댓글", post3);
        Comment comment8 = new Comment("8번 댓글", post4);
        Comment comment9 = new Comment("9번 댓글", post5);
        commentRepository.save(comment1);
        commentRepository.save(comment2);
        commentRepository.save(comment3);
        commentRepository.save(comment4);
        commentRepository.save(comment5);
        commentRepository.save(comment6);
        commentRepository.save(comment7);
        commentRepository.save(comment8);
        commentRepository.save(comment9);

    }

}
