package com.advancestudy.domain.comment.repository;

import com.advancestudy.common.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
