package com.andy.springdemo.service.impl;

import com.andy.springdemo.entity.entity.Good;
import com.andy.springdemo.mapper.GoodMapper;
import com.andy.springdemo.service.GoodService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class GoodServiceImpl extends ServiceImpl<GoodMapper, Good> implements GoodService {
}
