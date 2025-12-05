package com.advancestudy.domain.post.model.dto;

import com.advancestudy.common.entity.Post;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PostDto {

    private Long id;
    private String content;
    private String userName;

    public static PostDto from(Post post) {
        return new PostDto(post.getId(), post.getContent(), post.getUser().getUsername());
    }

}
