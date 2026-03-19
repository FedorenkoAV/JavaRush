package com.javarush.task.task27.task2712;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class RandomOrderGeneratorTask implements Runnable {

    private final List<Tablet> tablets;
    private final int interval;

    public RandomOrderGeneratorTask(List<Tablet> tablets, int interval) {
        this.tablets = tablets;
        this.interval = interval;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            int i = (int) (Math.random() * tablets.size());
            Tablet currentTablet = tablets.get(i);
            currentTablet.createTestOrder();
            try {
                TimeUnit.MILLISECONDS.sleep(interval);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}





























