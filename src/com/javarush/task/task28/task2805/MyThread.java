package com.javarush.task.task28.task2805;

import java.util.concurrent.atomic.AtomicInteger;

public class MyThread extends Thread{

    private int groupMaxPriority = Thread.MAX_PRIORITY;
    private static final AtomicInteger currentPriority = new AtomicInteger(0);

    public MyThread() {
        prioritySetter();
    }

    public MyThread(Runnable target) {
        super(target);
        prioritySetter();
    }

    public MyThread(ThreadGroup group, Runnable target) {
        super(group, target);
        groupMaxPriority = group.getMaxPriority();
        prioritySetter();
    }

    public MyThread(String name) {
        super(name);
        prioritySetter();
    }

    public MyThread(ThreadGroup group, String name) {
        super(group, name);
        groupMaxPriority = group.getMaxPriority();
        prioritySetter();
    }

    public MyThread(Runnable target, String name) {
        super(target, name);
        prioritySetter();
    }

    public MyThread(ThreadGroup group, Runnable target, String name) {
        super(group, target, name);
        groupMaxPriority = group.getMaxPriority();
        prioritySetter();
    }

    public MyThread(ThreadGroup group, Runnable target, String name, long stackSize) {
        super(group, target, name, stackSize);
        groupMaxPriority = group.getMaxPriority();
        prioritySetter();
    }

    private void prioritySetter () {
        currentPriority.incrementAndGet();
        if(currentPriority.get() > Thread.MAX_PRIORITY) {
            currentPriority.set(Thread.MIN_PRIORITY);
        }
        setPriority(Math.min(currentPriority.get(), groupMaxPriority));
    }
}







































