package com.microservice.user.service.impl;

import com.microservice.user.mapper.UserMapper;
import com.microservice.user.pojo.User;
import com.microservice.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper um;
    @Override
    public User getById(Long id) {
        User user=um.getById(id);

        return user;
    }
}
