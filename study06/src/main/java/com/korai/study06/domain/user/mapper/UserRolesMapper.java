package com.korai.study06.domain.user.mapper;

import com.korai.study06.domain.user.entity.UserRoles;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserRolesMapper {
    int insert(UserRoles userRoles);
}
