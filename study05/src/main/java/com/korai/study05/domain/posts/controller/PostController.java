package com.korai.study05.domain.posts.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.domain.posts.dto.PostResp;
import com.korai.study05.domain.posts.mapper.PostMapper;
import com.korai.study05.domain.posts.service.PostService;
import com.korai.study05.global.response.ApiResponse;
import com.korai.study05.global.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final PostMapper postMapper;


    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreatePostReq createPostReq){
        System.out.println(createPostReq);

        return ResponseEntity.ok(ApiResponse.ok(postService.register(createPostReq)));
    }

//    @GetMapping
//    public  ResponseEntity<?> postUsers(@RequestParam int id, @RequestParam String title, @RequestParam String content ){
//
//        System.out.println("작성자 아이디 : " + id);
//        System.out.println("제목 : " + title);
//        System.out.println("내용 : " + content);
//
//        return ResponseEntity.ok(ApiResponse.ok());
//
//    }

    //어떤 요청을 받아서 어떤 응답을 할 것인지 생각하기
    //1~3페이지 등 10명씩, 20명씩, 30ㅅ명씩 보여줄건지 생각하기 => 몇명씩 보여줄건지
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PostResp>>> getPosts(@RequestParam int page, @RequestParam int size){
        System.out.println(page);
        System.out.println(size);
        return ResponseEntity.ok(ApiResponse.ok(postService.getPosts(page, size)));
    }

}
