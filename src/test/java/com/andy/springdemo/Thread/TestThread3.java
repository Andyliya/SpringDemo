package com.andy.springdemo.Thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ArrayBlockingQueue;

/**
 * @author b50011366
 * @description: TODO TestThread3
 * @date 2024/10/9 16:20
 */
public class TestThread3 {

    @Test
    public void run() {
        ArrayBlockingQueue<String> queue = new ArrayBlockingQueue<>(1);
        Producer producer = new Producer(queue);
        Consumer consumer = new Consumer(queue);
        producer.setName("生产者");
        consumer.setName("消费者");
        consumer.start();
        producer.start();
    }

    public class Producer extends Thread {
        ArrayBlockingQueue<String> queue;

        public Producer(ArrayBlockingQueue<String> queue) {
            this.queue = queue;
        }


        //        1.循环
//        2.同步代码块
//        3.判断共享数据是否到底末尾(到达末尾)
//        4.没有到达末尾,执行逻辑
        @Override
        public void run() {
            while (true) {
                try {
                    queue.put("产品");
                    System.out.println("生产了一个产品");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

    }

    public class Consumer extends Thread {
        ArrayBlockingQueue<String> queue;

        public Consumer(ArrayBlockingQueue<String> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    queue.take();
                    System.out.println("消费了一个产品");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }


}
