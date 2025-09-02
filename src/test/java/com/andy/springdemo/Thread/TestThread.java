package com.andy.springdemo.Thread;

import org.junit.jupiter.api.Test;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/**
 * @author b50011366
 * @description: TODO TestThread
 * @date 2024/10/9 11:08
 */
public class TestThread {
    public static void main(String[] args) {
        Sail sail1 = new Sail();
        Sail sail2 = new Sail();
        Sail sail3 = new Sail();
        sail1.setName("窗口1");
        sail2.setName("窗口2");
        sail3.setName("窗口3");
        sail1.start();
        sail2.start();
        sail3.start();
    }

    @Test
    public void Run() throws ExecutionException, InterruptedException {
        Thread thread1 = new ExThread("继承线程");
        //优先级1-10,默认5
        thread1.setPriority(10);
        thread1.getPriority();
        //开启守护进程
        thread1.setDaemon(true);
        Thread thread2 = new Thread(new ImplRunnable());

        //创建执行对象
        ImpCallable impCallable = new ImpCallable();
        //创建FutureTask管理多线程结果
        FutureTask<Integer> futureTask = new FutureTask<>(impCallable);
        Thread thread3 = new Thread(futureTask);
        thread1.start();
        Thread.sleep(1000);
        thread2.start();
        thread3.start();
        System.out.println(futureTask.get());
    }

    @Test
    public void TestPool() {
        //使用固定线程池
        ExecutorService e = Executors.newFixedThreadPool(5);
        e.submit(new ExThread());
        e.execute(new ExThread());
//        e.execute(new ImplRunnable());
    }

    class ExThread extends Thread {
        public ExThread() {
        }

        public ExThread(String name) {
            super(name);
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName()+"继承Thread: " + getName() + getPriority());
        }
    }

    class ImplRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("实现Runnable");
        }
    }

    class ImpCallable implements Callable<Integer> {
        @Override
        public Integer call() {
            int result = 0;
            for (int i = 0; i < 10; i++) {
                result = result + i;
            }
            System.out.println("实现Callable<结果类型>");
            return result;
        }
    }

    class Sail1 implements Runnable {
        int ticket = 0;

        @Override
        public void run() {
            while (true) {
                synchronized (Sail1.class) {
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    if (ticket == 100) {
                        break;
                    } else ticket++;
                }
            }
        }
    }


}
