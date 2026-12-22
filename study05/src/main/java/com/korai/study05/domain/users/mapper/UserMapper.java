    package com.korai.study05.domain.users.mapper;

    import com.korai.study05.domain.users.entity.User;
    import org.apache.ibatis.annotations.Mapper;

    @Mapper
    public interface UserMapper {
        int insert(User user);

    }
