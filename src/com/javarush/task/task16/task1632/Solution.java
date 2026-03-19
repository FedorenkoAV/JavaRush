package com.javarush.task.task16.task1632;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static List<Thread> threads = new ArrayList<>(5);

    static {
        threads.add(new Thread1());
        threads.add(new Thread2());
        threads.add(new Thread3());
        threads.add(new Thread4());
        threads.add(new Thread5());
    }

    public static void main(String[] args) {
        for (Thread t : threads) {
            t.start();
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Прерываю Нить №2 и Нить №3.");
        threads.get(1).interrupt();
        threads.get(2).interrupt();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Нить №2 в состоянии: " + threads.get(1).getState());
        System.out.println("Нить №3 в состоянии: " + threads.get(2).getState());
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Прерываю Нить №4.");
        Message message = (Thread4)threads.get(3);
        message.showWarning();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Нить №4 в состоянии: " + threads.get(3).getState());

        System.out.println("Основной поток прекратил работу.");
    }
}