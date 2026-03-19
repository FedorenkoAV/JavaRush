package com.javarush.task.task25.task2508;

public class TaskManipulator implements Runnable, CustomThreadManipulator {

    Thread thread;

    @Override
    public void run() {
        try {
            Thread.sleep(0, 500);
            do {
                System.out.println(thread.getName());
                Thread.sleep(100);
            } while (!thread.isInterrupted());
        } catch (InterruptedException ignored) {
        }

    }

    @Override
    public void start(String threadName) {
        thread = new Thread(this, threadName);
        thread.start();
    }

    @Override
    public void stop() {
        thread.interrupt();
    }
}






























