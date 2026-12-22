package com.korai.study05.domain.users.controller;

import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.domain.users.service.UserService;
import com.korai.study05.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    //요청 : 이 함수를 호출하는 행위
    //요청은 여러방법으로 가능, axios, postman, path, swagger
    //컨트롤러는 입출구임
    //ResponseEntity : 응답 할 때 사용되는 엔티티
    //CreateUserReq 여기있는 클래스를 검사하는거임
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateUserReq createUserReq){
        //RequestBody는 프론트에서 날린 데이터를 미리 톰캣이 보고 객체로 하나 만들어줌
        //우리는 그 객체를 그대로 전달 해서 사용하면 됨
        System.out.println(createUserReq);
        return ResponseEntity.ok(ApiResponse.ok(userService.register(createUserReq)));
    }

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam int page, @RequestParam int size){
        System.out.println("페이지번호 : " + page);
        System.out.println("행개수 : " + size);

        return ResponseEntity.ok(ApiResponse.ok(userService.getUsers(page, size)));
    }

    @GetMapping("/{id}")
    //PathVariable : ("/api/users/id") 여기서 id에 내가 10 넣으면 users다음 10주소창에 들어감
    public ResponseEntity<?> getUser(@PathVariable int id){
        return ResponseEntity.ok(null);
    }


}
