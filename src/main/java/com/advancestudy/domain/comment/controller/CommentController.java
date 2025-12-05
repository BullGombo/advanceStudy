package com.advancestudy.domain.comment.controller;

import com.advancestudy.domain.comment.model.dto.CommentDto;
import com.advancestudy.domain.comment.model.request.CreateCommentRequest;
import com.advancestudy.domain.comment.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/comment")
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/{postId}")
    public ResponseEntity<CommentDto> createComment(@PathVariable Long postId, @RequestBody CreateCommentRequest request) {
        return ResponseEntity.ok(commentService.createComment(postId, request.getContent()));
    }
}
