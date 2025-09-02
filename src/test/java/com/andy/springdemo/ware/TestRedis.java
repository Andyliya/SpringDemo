package com.andy.springdemo.ware;

import com.andy.springdemo.entity.entity.Order;
import com.andy.springdemo.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import redis.clients.jedis.Jedis;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

@SpringBootTest
public class TestRedis {

    public static final Long userId = 1L;
    private static final long BEGIN_TIME = 1704067200;
    Jedis jedis = new Jedis("10.81.2.197", 6379);
    @Autowired
    private RedissonClient redissonClient;
    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private UserMapper userMapper;


    @Test
    public void status() {
        redisTemplate.opsForValue().set("connect", "连接成功");
        String result1 = (String) redisTemplate.opsForValue().get("connect");
        System.out.println(result1);
        stringRedisTemplate.opsForValue().set("connect", "连接成功");
        String result = stringRedisTemplate.opsForValue().get("connect");
        System.out.println(result);
    }

    @Test
    public void Run() {
        System.out.println(getOrder(1L, 1L, 1));
//        System.out.println(delOrder(1L));
//        for (int i = 0; i < 10; i++) {
//            System.out.println(nextId("nextId"));
//        }

//        Good good=new Good(1L,"香辣鸡腿堡",6.00);
//        redisTemplate.opsForValue().set("good:1",good);
//        System.out.println(orderService.addOrder(1L,1L,1));
//        System.out.println(likes(1000));
//        jedis.set("name","andy");
//        System.out.println(jedis.get("name"));
    }


    public Long like(int articleId, int userId) {
        return jedis.sadd("like:" + articleId, String.valueOf(userId));
    }

    public Long relike(int articleId, int userId) {
        return jedis.srem("like:" + articleId, String.valueOf(userId));
    }

    public Long likes(int articleId) {
        return jedis.scard("like:" + articleId);
    }

    public Boolean islike(int articleId, int userId) {
        return jedis.sismember("like:" + articleId, String.valueOf(userId));
    }

    public long nextId(String prefix) {
        //生成时间戳
        LocalDateTime now = LocalDateTime.now();
        long timestamp = now.toEpochSecond(ZoneOffset.UTC) - BEGIN_TIME;
        String data = now.format(DateTimeFormatter.ofPattern("yyyy:MM:dd"));
        long count = stringRedisTemplate.opsForValue().increment(prefix + ":" + data);
        return timestamp << 32 | count;
    }

    @Test
    //利用redis实现分布式锁
    public void redisLock() {
        RLock lock = redissonClient.getLock("lock");
        boolean isLock = lock.tryLock();
        if (isLock) {
            try {
                System.out.println("获取到锁，执行业务逻辑");
                //业务逻辑
            } finally {
                lock.unlock();
            }
        }
    }

    //新增购物车
    public String addCart(Long userId, Long goodId, int quantity) {
        String orderKey = "order:" + userId;
        String goodKey = "good:" + goodId;
        //订单商品列表数据存放在map里
        HashMap<String, Order> map = (HashMap<String, Order>) redisTemplate.opsForValue().get(orderKey);
        if (map == null) map = new HashMap<>();
        //已存在该商品,增加数量
        if (map.containsKey(goodId.toString())) {
            Order order = map.get(goodId.toString());
            System.out.println(order);
            order.setQuantity(order.getQuantity() + quantity);
            redisTemplate.opsForValue().set(orderKey, map);
            return "新增成功1";
        }
        //不存在商品,获取商品信息并存入
//        Good good = (Good) redisTemplate.opsForValue().get(goodKey);
        Order order = new Order(nextId("orderId"), userId, goodId, quantity);
        map.put(goodId.toString(), order);
        redisTemplate.opsForValue().set(orderKey, map);
        return "新增成功";
    }

    public String upOrder(Long userId, Long goodId, int quantity) {
        String orderKey = "order:" + userId;
        String goodKey = "good:" + goodId;
        //订单商品列表数据存放在map里
        HashMap<String, Order> map = (HashMap<String, Order>) redisTemplate.opsForValue().get(orderKey);
        if (map == null) map = new HashMap<>();
        //已存在该商品,增加数量
        if (map.containsKey(goodId.toString())) {
            Order order = map.get(goodId.toString());
            order.setQuantity(quantity);
            redisTemplate.opsForValue().set(orderKey, map);
            return "修改成功";
        }
        //不存在商品,获取商品信息并存入
//        Good good = (Good) redisTemplate.opsForValue().get(goodKey);
        Order order = new Order(nextId("orderId"), userId, goodId, quantity);
        map.put(goodId.toString(), order);
        redisTemplate.opsForValue().set(orderKey, map);
        return "新增成功";
    }

    public HashMap<String, Order> getOrder(Long userId, Long goodId, int num) {
        String orderKey = "order:" + userId;
        HashMap<String, Order> map;
        map = (HashMap<String, Order>) redisTemplate.opsForValue().get(orderKey);
        return map;
    }

    public boolean delOrder(Long orderId) {
        String orderKey = "order:" + userId;
        HashMap<String, Order> map = (HashMap<String, Order>) redisTemplate.opsForValue().get(orderKey);
        map.remove(orderId.toString());
        redisTemplate.opsForValue().set(orderKey, map);
        return true;
    }


}
