package com.andy.springdemo.ware;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

@SpringBootTest
public class TestMySql {
    @Autowired
    private DataSource dataSource;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    public void status() throws SQLException {
        Connection connection = dataSource.getConnection();
        DatabaseMetaData metaData = connection.getMetaData();
        System.out.println("连接成功:" + metaData.getDatabaseProductName() + metaData.getDatabaseProductVersion());
    }

    @Test
    public void start() {
        String SQL = "SELECT * FROM tb_hotel WHERE id =1";
        System.out.println(jdbcTemplate.queryForList(SQL));
    }
}
