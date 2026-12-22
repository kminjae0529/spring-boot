package com.korai.study05.domain.posts.mapper;

import com.korai.study05.domain.posts.entity.Post;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PostMapper {
    int insert(Post post);
}
