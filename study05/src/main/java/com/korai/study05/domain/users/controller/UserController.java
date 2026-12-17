package com.korai.study05.domain.users.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateUserReq createUserReq){
        System.out.println(createUserReq);
        int newUserId = 101;
        return ResponseEntity.ok(ApiResponse.ok(newUserId));
    }

    @GetMapping
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.ok(null);
    }

    @GetMapping("/{id}")
    //PathVariable : ("/api/users/id") 여기서 id에 내가 10 넣으면 users다음 10주소창에 들어감
    public ResponseEntity<?> getUser(@PathVariable int id){
        return ResponseEntity.ok(null);
    }
}
