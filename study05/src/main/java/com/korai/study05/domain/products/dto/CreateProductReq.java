package com.korai.study05.domain.products.dto;

import com.korai.study05.domain.products.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateProductReq {
    private String productName;
    private String quantity;
    private String price;

    public Product toProduct(){
        return new Product(productName, quantity, price);
    }
}
