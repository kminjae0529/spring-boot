package com.korai.study05.domain.posts.dto;

import com.korai.study05.domain.posts.entity.Post;
import com.korai.study05.domain.users.entity.User;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePostReq {
    @Min(value = 1)
    private int postId; //not null
    private int userId; //0 < userId
    @Pattern(regexp = "^[\\s\\S]{2,}$" , message = "2글자 이상 입력하세요")
    private String title;   //2글자   이상
    @Pattern(regexp = "^[\\s\\S]{2,}$" , message = "2글자 이상 입력하세요")
    private String content; //2글자 이상

    public Post toPost(){

        return new Post(postId, userId, title, content);
    }
}
