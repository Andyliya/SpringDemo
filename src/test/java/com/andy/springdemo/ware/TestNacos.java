package com.andy.springdemo.ware;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestNacos {
    @Value("${nacos.config.base}")
    private String base;

    @Test
    public void Run() {
        System.out.println(base);
    }
}
