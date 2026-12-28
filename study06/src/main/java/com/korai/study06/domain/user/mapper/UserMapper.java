package com.korai.study06.domain.user.mapper;

import com.korai.study06.domain.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    int insert(User user);

    User findUserById(@Param("userId") int userId);

    User findUserByNickname(@Param("nickname") String nickname);
}
