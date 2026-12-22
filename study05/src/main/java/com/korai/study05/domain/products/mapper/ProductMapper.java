package com.korai.study05.domain.products.mapper;

import com.korai.study05.domain.products.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper {
    int insert(Product product);
}
