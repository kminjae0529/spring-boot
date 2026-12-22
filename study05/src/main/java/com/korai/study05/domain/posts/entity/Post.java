package com.korai.study05.domain.posts.entity;

import com.korai.study05.domain.posts.dto.PostResp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    //PostResp랑 내용이 똑같지만, 하는 역할이 다리고 분리시켜야 함
    private int postId;
    private int userId;
    private String title;
    private String content;
    private LocalDateTime createAt;

    public Post(int postId, int userId, String title, String content) {
        this.postId = postId;
        this.userId = userId;
        this.title = title;
        this.content = content;
    }

    public PostResp toPostResp() {
        return new PostResp(postId, userId, title, content);
    }
}
