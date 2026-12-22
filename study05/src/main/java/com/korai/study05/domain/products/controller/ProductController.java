package com.korai.study05.domain.products.controller;

import com.korai.study05.domain.products.productdto.CreateProductReq;
import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateProductReq createProductReq){
        System.out.println(createProductReq);
        return ResponseEntity.ok(ApiResponse.ok());
    }
}