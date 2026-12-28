package com.korai.study06.domain.user.mapper;

import com.korai.study06.domain.user.entity.RefreshTokens;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RefreshTokenMapper {
    int insert(RefreshTokens refreshTokens);

    int revoke(@Param("tokenHash") String tokenHash);

    int revokeAllByUserId(@Param("userId") int userId);
}
