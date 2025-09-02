package com.andy.springdemo.Thread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Sail extends Thread {
    static int ticket = 0;
    static Lock lock=new ReentrantLock();

    @Override
    public void run() {
        while (true) {
            //要使用同一把锁(唯一锁对象)
//            synchronized (Sail.class) {
            lock.lock();
            try {
                if (ticket < 100) {
                    Thread.sleep(100);
                    ticket++;
                    System.out.println(getName() + "正在卖" + ticket);
                } else break;
            }catch (InterruptedException e){e.printStackTrace();}
            finally {
                lock.unlock();
            }
//            }
        }
    }
}
