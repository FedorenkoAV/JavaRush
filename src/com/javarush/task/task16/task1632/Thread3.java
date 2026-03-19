package com.javarush.task.task16.task1632;

public class Thread3 extends Thread {
    @Override
    public void run() {
        try {
            while (!interrupted()) {
                System.out.println("Ура");
                sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("InterruptedException");
        }

    }
}