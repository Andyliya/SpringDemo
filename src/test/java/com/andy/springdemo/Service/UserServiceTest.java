package com.andy.springdemo.Service;

import com.andy.springdemo.entity.entity.User;
import com.andy.springdemo.mapper.UserMapper;
import com.andy.springdemo.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author b50011366
 * @description: TODO Service
 * @date 2024/10/28 17:34
 */
@SpringBootTest
public class UserServiceTest {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserService userService;
    @Test
    public void Run(){
        System.out.println(userMapper.selectList(new QueryWrapper<User>().eq("id",1L)));
    }
}
