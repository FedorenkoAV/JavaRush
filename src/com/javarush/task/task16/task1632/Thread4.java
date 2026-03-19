package com.javarush.task.task16.task1632;

public class Thread4 extends Thread implements Message {
    private boolean isRunning = true;
    @Override
    public void run() {

        try {
            while (isRunning) {
                sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("InterruptedException");
        }
    }

    @Override
    public void showWarning() {
        isRunning = false;

    }
}