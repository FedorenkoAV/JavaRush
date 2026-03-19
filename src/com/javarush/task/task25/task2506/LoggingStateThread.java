package com.javarush.task.task25.task2506;

public class LoggingStateThread extends Thread {

    private final Thread thread;

    public LoggingStateThread(Thread thread) {
        this.thread = thread;
    }

    @Override
    public void run() {
        State state = null;
        State newState;
        do {
            newState = thread.getState();
            if (state != newState) {
                state = newState;
                System.out.println(state);
            }
        } while (state != State.TERMINATED);
    }
}











