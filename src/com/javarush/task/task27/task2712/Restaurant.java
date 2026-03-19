package com.javarush.task.task27.task2712;

import com.javarush.task.task27.task2712.kitchen.Cook;
import com.javarush.task.task27.task2712.kitchen.Order;
import com.javarush.task.task27.task2712.kitchen.Waiter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Restaurant {
    private static final LinkedBlockingQueue<Order> ORDER_QUEUE = new LinkedBlockingQueue<>();
    private static final int ORDER_CREATING_INTERVAL = 100;

    public static void main(String[] args) {
        Waiter waiter = new Waiter();
        DirectorTablet directorTablet = new DirectorTablet();

        List<Cook> cooks = new ArrayList<>();
        cooks.add(new Cook("Amigo"));
        cooks.add(new Cook("Diego"));
        cooks.add(new Cook("John"));
        List<Thread> threads = new ArrayList<>();
        for (Cook cook : cooks) {
            cook.setQueue(ORDER_QUEUE);
            cook.addObserver(waiter);
            threads.add(new Thread(cook));
        }

        List<Tablet> tablets = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Tablet tablet = new Tablet(i);
            tablet.setQueue(ORDER_QUEUE);
            tablets.add(tablet);
        }
        threads.add(new Thread(new RandomOrderGeneratorTask(tablets, ORDER_CREATING_INTERVAL)));
        for (Thread thread : threads) {
            thread.start();
        }
        try {
            TimeUnit.SECONDS.sleep(1L);
        } catch (InterruptedException e) {

        }
        for (Thread thread : threads) {
            thread.interrupt();
        }
        directorTablet.printAdvertisementProfit();
        directorTablet.printCookWorkloading();
        directorTablet.printActiveVideoSet();
        directorTablet.printArchivedVideoSet();
    }
}






























