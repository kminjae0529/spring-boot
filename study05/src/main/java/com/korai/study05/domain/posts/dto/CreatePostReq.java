package com.korai.study05.domain.posts.dto;

import com.korai.study05.domain.posts.entity.Post;
import com.korai.study05.domain.users.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePostReq {
    private int postId;
    private int userId;
    private String title;
    private String content;

    public Post toPost(){

        return new Post(postId, userId, title, content);
    }
}
