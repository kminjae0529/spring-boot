package com.korai.study06.domain.user.mapper;

import com.korai.study06.domain.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    int insert(User user);

//    List<User> findUsers(@Param("offset") int offset,@Param("size") int size);
//    int countUsers();
//    User findUserById(@Param("userId") int userId);

    User findUserByNickname(@Param("nickname") String nickname);

    int updateEmailVerified(@Param("userId") int userId);

}
