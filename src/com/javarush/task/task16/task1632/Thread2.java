package com.javarush.task.task16.task1632;

public class Thread2 extends Thread {
    @Override
    public void run() {
        try {
            while (true) {
                sleep(0);
            }
        } catch (InterruptedException e) {
            System.out.println("InterruptedException");
        }

    }
}