package com.korai.study05.domain.users.service;

import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.domain.users.dto.UserResp;
import com.korai.study05.domain.users.entity.User;
import com.korai.study05.domain.users.mapper.UserMapper;
import com.korai.study05.global.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {

    //스프링 부트에서 객체주입할 때 상수로 하는게 좋음
    private final UserMapper userMapper;

    public Map<String, Object> register(CreateUserReq createUserReq){

        User user = createUserReq.toUser();

        userMapper.insert(user);    //최종 DB에 저장되는 코드

        return Map.of("userId", user.getUserId(),
                      "username", user.getUsername());
    }

    public PageResponse<UserResp> getUsers(int page, int size){
        //SQL 쿼리(XML)에서 사용되는 offset임
        int offset = (page-1) * size;

        List<User> foundUsers =  userMapper.findUsers(offset, size);

        int totalElements = userMapper.countUsers();

        List<UserResp> content = foundUsers.stream().map(user -> user.toUserResp()).toList();

        return new PageResponse<>(content, page, size, totalElements);
    }

}
