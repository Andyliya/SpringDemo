package com.andy.springdemo.service.impl;

import com.andy.springdemo.entity.entity.Hotel;
import com.andy.springdemo.mapper.HotelMapper;
import com.andy.springdemo.service.HotelService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class HotelServiceImpl extends ServiceImpl<HotelMapper, Hotel> implements HotelService {

}
