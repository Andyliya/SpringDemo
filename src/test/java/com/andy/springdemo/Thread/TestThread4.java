package com.andy.springdemo.Thread;

/**
 * @author b50011366
 * @description: TODO TestThread4
 * @date 2024/10/9 16:37
 */
public class TestThread4 {
    public static int count = 20;

    public static void main(String[] args) {
        Sail2 sail1 = new Sail2();
        sail1.setName("窗口1");
        Sail2 sail2 = new Sail2();
        sail2.setName("窗口2");
        Sail2 sail3 = new Sail2();
        sail3.setName("窗口3");
        Sail2 sail4 = new Sail2();
        sail4.setName("窗口4");
        sail1.start();sail2.start();sail3.start();sail4.start();
    }



}
