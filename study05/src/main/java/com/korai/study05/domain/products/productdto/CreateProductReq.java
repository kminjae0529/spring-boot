package com.korai.study05.domain.products.productdto;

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
}
