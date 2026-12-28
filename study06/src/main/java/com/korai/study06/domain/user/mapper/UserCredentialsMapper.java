package com.korai.study06.domain.user.mapper;

import com.korai.study06.domain.user.entity.UserCredentials;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserCredentialsMapper {
    int insert(UserCredentials userCredentials);
}
