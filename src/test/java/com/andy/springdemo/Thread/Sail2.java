package com.andy.springdemo.Thread;

public class Sail2 extends Thread {
    public static int count=20;
        @Override
        public void run() {
            while (true) {
                synchronized (Sail.class) {
                    if (count == 0) break;
                    else {
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println(getName() + "售出" + count);
                        count--;
                    }
                }
            }
        }
    }
