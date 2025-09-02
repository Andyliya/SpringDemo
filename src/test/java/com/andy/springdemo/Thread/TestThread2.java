package com.andy.springdemo.Thread;

import org.junit.jupiter.api.Test;

/**
 * @author b50011366
 * @description: TODO TestThread2
 * @date 2024/10/9 15:42
 */
public class TestThread2 {
    public static int foodFlag = 0;
    public static int count = 0;
    public static Object fyObject = new Object();

    public class Producer extends Thread {

//        1.循环
//        2.同步代码块
//        3.判断共享数据是否到底末尾(到达末尾)
//        4.没有到达末尾,执行逻辑
        @Override
        public void run() {
            while (true) {
                synchronized (fyObject) {
                    if (count == 10) break;
                    else {
                        if (foodFlag==1){
                            System.out.println(getName()+":已经有"+(count+1)+"并等待");
                            try {
                                fyObject.wait();
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        else {
                            System.out.println(getName()+":没了,做"+(count+1)+"并唤醒消费");
                            foodFlag=1;
                            fyObject.notify();
                        }
                    }
                }
            }
        }

    }

    public class Consumer extends Thread {
        @Override
        public void run() {
            while (true) {
                synchronized (fyObject) {
                    if (count == 10) break;
                    else {
                        if (foodFlag == 0) {
                            System.out.println(getName()+":没有,等待");
                            try {
                                fyObject.wait();
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        } else {
                            count++;
                            System.out.println(getName()+":有,消费"+count+"并通知生产");
                            fyObject.notify();
                            foodFlag=0;
                        }
                    }
                }
            }
        }
    }

    @Test
    public void run(){
        Producer producer=new Producer();
        Consumer consumer=new Consumer();
        producer.setName("生产者");consumer.setName("消费者");
       consumer.start(); producer.start();
    }




}
