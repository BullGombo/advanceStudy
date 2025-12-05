package com.advancestudy.domain.post.model.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@Getter
@NoArgsConstructor
public class CreatePostRequest {

    private String content;

}
