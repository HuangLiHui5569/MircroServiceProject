package com.microservice.user.service;

import com.microservice.user.pojo.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UserService {


    User getById(Long id);
}
