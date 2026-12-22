package com.korai.study05.domain.posts.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.global.response.ApiResponse;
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

    @GetMapping
    public  ResponseEntity<?> postUsers(@RequestParam int id, @RequestParam String title, @RequestParam String content ){

        System.out.println("작성자 아이디 : " + id);
        System.out.println("제목 : " + title);
        System.out.println("내용 : " + content);

        return ResponseEntity.ok(ApiResponse.ok());

    }


}
