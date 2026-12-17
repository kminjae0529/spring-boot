package com.korai.study05.domain.posts.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/posts")
public class PostController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreatePostReq createPostReq){
        System.out.println(createPostReq);
        int postId = 102;
        return ResponseEntity.ok(postId);
    }

}
