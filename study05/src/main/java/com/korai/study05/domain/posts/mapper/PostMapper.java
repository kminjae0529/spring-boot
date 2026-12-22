package com.korai.study05.domain.posts.mapper;

import com.korai.study05.domain.posts.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PostMapper {
    int insert(Post post);
    List<Post> findPosts(@Param("offset") int offset, @Param("size") int size);
    int countPosts();
}
