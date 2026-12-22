package com.korai.study05.domain.posts.service;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.domain.posts.dto.PostResp;
import com.korai.study05.domain.posts.entity.Post;
import com.korai.study05.domain.posts.mapper.PostMapper;
import com.korai.study05.global.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PostService {
    //오토와이어, 객체주입이 필요
    private final PostMapper postMapper;

    public Map<String, Object> register(CreatePostReq createPostReq){

        Post post = createPostReq.toPost();

        postMapper.insert(post);

        return Map.of("postId", post.getPostId(),
                        "userId", post.getUserId());
    }

    public PageResponse<PostResp> getPosts(int page, int size){
        //SQL 쿼리(XML)에서 사용되는 offset임
        int offset = (page-1) * size;

        List<Post> foundPosts = postMapper.findPosts(offset, size);

        int totalElements = postMapper.countPosts();

        List<PostResp> content = foundPosts.stream().map(post -> post.toPostResp()).toList();

        return new PageResponse<>(content, page, size, totalElements);
    }
}
