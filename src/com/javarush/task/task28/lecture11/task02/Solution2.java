package com.javarush.task.task28.lecture11.task02;

import java.util.concurrent.*;

import static java.lang.Thread.sleep;

public class Solution2 {
    static Runnable runnable = new Runnable() {
        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getThreadGroup().getName());
            try {
                sleep(ThreadLocalRandom.current().nextLong(100, 10000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    };
    public static void main(String[] args) {
        ThreadGroup threadGroup = new ThreadGroup("TG1");
        ThreadFactory tf = new ThreadFactory() {
            @Override
            public Thread newThread(Runnable r) {
                return new Thread(threadGroup, runnable);
            }
        };
//        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE,
//                60L, TimeUnit.SECONDS,
//                new SynchronousQueue<Runnable>(), tf);
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) Executors.newCachedThreadPool(tf);
        for (int i = 0; i < 100; i++) {
            threadPoolExecutor.execute(runnable);
        }
//        threadPoolExecutor.shutdown();

    }
}
