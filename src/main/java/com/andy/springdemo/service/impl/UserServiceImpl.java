package com.andy.springdemo.service.impl;

import com.andy.springdemo.entity.entity.User;
import com.andy.springdemo.mapper.UserMapper;
import com.andy.springdemo.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {
    @Autowired
    private UserMapper userMapper;

}
