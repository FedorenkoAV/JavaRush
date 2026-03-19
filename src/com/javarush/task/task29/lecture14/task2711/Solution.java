package com.javarush.task.task29.lecture14.task2711;

import java.util.concurrent.CountDownLatch;

/*
CountDownLatch
http://java-online.ru/concurrent-synchronizers.xhtml
*/

public class Solution {
//    private final Object lock = new Object();
//    private volatile boolean isWaitingForValue = true;

    CountDownLatch latch = new CountDownLatch(1);

    public void someMethod() throws InterruptedException {
//        synchronized (lock) {
//            while (isWaitingForValue) {
//                lock.wait();
//            }
            latch.countDown();
            latch.await();
            retrieveValue();

//            isWaitingForValue = false;
//            lock.notify();
//        }
    }

    void retrieveValue() {
        System.out.println("Value retrieved.");
    }

    public static void main(String[] args) {
        new Solution();

    }
}






























