package com.javarush.task.task28.lecture11.task01;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import static java.lang.Thread.sleep;

public class Solution {

    static Runnable runnable = new Runnable() {
        @Override
        public void run() {
            try {
                sleep(ThreadLocalRandom.current().nextLong(100, 10000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    };

    public static void main(String[] args) {
        ThreadGroup threadGroup = new ThreadGroup("TG1");
        for (int i = 0; i < 100; i++) {
            new Thread(threadGroup, runnable).start();
        }
        int activeCount;
        while ((activeCount = threadGroup.activeCount()) > 0) {
            Thread[] threads = new Thread[activeCount];
            threadGroup.enumerate(threads);
            System.out.println("Active threads:");
            for (Thread th : threads) {
                System.out.println(th.getName() + " " + th.getThreadGroup().getName());
            }
            System.out.println("----------------------------------------------");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}