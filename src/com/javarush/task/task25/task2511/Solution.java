package com.javarush.task.task25.task2511;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/*
Вооружаемся до зубов!
*/

public class Solution extends TimerTask {
    protected TimerTask original;
    protected final Thread.UncaughtExceptionHandler handler;

    public Solution(TimerTask original) {
        if (original == null) {
            throw new NullPointerException();
        }
        this.original = original;
        this.handler = (t, e) -> {
            String stars = t.getName().replaceAll(".", "*");
            String message = e.getMessage().replaceAll(t.getName(), stars);
            System.out.println(message);
        };
    }

    public void run() {
        try {
            original.run();
        } catch (Throwable cause) {
            Thread currentThread = Thread.currentThread();
            handler.uncaughtException(currentThread, new Exception("Blah " + currentThread.getName() + " blah-blah-blah", cause));
        }
    }

    public long scheduledExecutionTime() {
        return original.scheduledExecutionTime();
    }

    public boolean cancel() {
        return original.cancel();
    }

    public static void main(String[] args) {
//        Timer timer = new Timer("Thread-0");
//        TimerTask timerTask = new TimerTask() {
//            @Override
//            public void run() {
//                final float value = new Random().nextInt(46) - 10f;
//                System.out.println("Value: " + value);
//                int i = 2/0;
//            }
//        };
//        TimerTask solution = new Solution(timerTask);
//        timer.scheduleAtFixedRate(solution, 0, 1000);
    }
}






























