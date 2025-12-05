package com.advancestudy.domain.post.repository;

import com.advancestudy.common.entity.Post;
import com.advancestudy.domain.post.model.dto.PostSummaryDto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // 내가 보낸 유저명과 일치하는 게시물을 전부 가져올건데, 댓글은 즉시 로딩으로 조인
//    @Query("SELECT p FROM Post p JOIN FETCH p.comments WHERE p.user.username = :username")
//    List<Post> findAllWithCommentsByUsername(@Param("username") String username);


    @EntityGraph(attributePaths = {"user", "comments"})
    List<Post> findByUserUsername(String username);


    // DTO Projection을 통한 최적화
    // DB에서 원하는 컬럼만 선택하여 DTO로 직접 매핑하는 방식
    @Query("""
    SELECT new com.advancestudy.domain.post.model.dto.PostSummaryDto(
        p.content,
        SIZE(p.comments)
    )
    FROM Post p
    WHERE p.user.username = :username
    """)
    List<PostSummaryDto> findAllWithCommentsByUsername(String username);

}
