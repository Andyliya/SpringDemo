package com.andy.springdemo.service;


import com.andy.springdemo.entity.entity.Order;
import com.baomidou.mybatisplus.extension.service.IService;

public interface OrderService extends IService<Order> {

    String addOrder(Long userId, Long goodId, int num);
}
