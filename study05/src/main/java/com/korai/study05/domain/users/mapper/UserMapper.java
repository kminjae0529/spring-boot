    package com.korai.study05.domain.users.mapper;

    import com.korai.study05.domain.users.entity.User;
    import org.apache.ibatis.annotations.Mapper;
    import org.apache.ibatis.annotations.Param;

    import java.util.List;

    @Mapper
    public interface UserMapper {
        int insert(User user);
        User findUserByUsername(@Param("username") String username);
        List<User> findUsers(@Param("offset") int offset, @Param("size") int size);
        int countUsers();
    }
