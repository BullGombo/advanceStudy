package com.advancestudy.domain.comment.service;

import com.advancestudy.common.entity.Comment;
import com.advancestudy.common.entity.Post;
import com.advancestudy.domain.comment.model.dto.CommentDto;
import com.advancestudy.domain.comment.repository.CommentRepository;
import com.advancestudy.domain.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentDto createComment(Long postId, String content) {

        Post post = postRepository.findById(postId).orElseThrow(
                () -> new IllegalArgumentException("등록된 Post가 없습니다.")
        );

        Comment comment = new Comment(content, post);

        commentRepository.save(comment);

        return CommentDto.from(comment);

    }

}
