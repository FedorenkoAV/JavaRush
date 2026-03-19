package com.javarush.task.task28.lecture11.task02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static java.lang.Thread.sleep;

public class Solution {
    static List<Thread> allThreads = new ArrayList<>();
    static Runnable runnable = new Runnable() {
        @Override
        public void run() {
            allThreads.add(Thread.currentThread());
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
            List<Thread> cloneAllThreads = new ArrayList<>(allThreads);
            cloneAllThreads.removeAll(Arrays.asList(threads));
            System.out.println("Dead threads:");
            for (Thread th : cloneAllThreads) {
//                if (th.getState().equals(Thread.State.TERMINATED)) {
                System.out.print(th.getName() + " ");
                System.out.println(th.getState());
//                }
            }
            System.out.println("----------------------------------------------");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println();
    }
}