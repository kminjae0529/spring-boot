package com.korai.study05.domain.student.controller;

import com.korai.study05.domain.student.dto.CreateStudentRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateStudentRequest createStudentRequest){
        System.out.println(createStudentRequest);
        return ResponseEntity.ok(null);
    }
}

