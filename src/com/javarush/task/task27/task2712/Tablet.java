package com.javarush.task.task27.task2712;

import com.javarush.task.task27.task2712.ad.AdvertisementManager;
import com.javarush.task.task27.task2712.ad.NoVideoAvailableException;
import com.javarush.task.task27.task2712.kitchen.Order;
import com.javarush.task.task27.task2712.kitchen.TestOrder;

import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.logging.Level;
import java.util.logging.Logger;

/* Класс Tablet это планшет, через который можно было бы сделать заказ;
   пока заказ готовится, на планшете показывалась реклама;
*/
public class Tablet {

    private LinkedBlockingQueue<Order> queue;
    public static java.util.logging.Logger logger = Logger.getLogger(Tablet.class.getName());

    private final int number; //номер планшета

    public Tablet(int number) {
        this.number = number;
    }

    //создает заказ из тех блюд, которые выберет пользователь.
    public Order createOrder() {
        try {
            Order order = new Order(this);
            return getOrder(order);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Console is unavailable.");
            return null;
        }
    }

    //случайным образом генерирует заказ со случайными блюдами не общаясь с реальным человеком
    public void createTestOrder() {
        try {
            getOrder(new TestOrder(this));
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Console is unavailable.");
        }
    }

    private Order getOrder(Order order) {
        if (order.isEmpty()) {
            return order;
        }
        ConsoleHelper.writeMessage(order.toString());
        try {
            new AdvertisementManager(order.getTotalCookingTime() * 60).processVideos();
        } catch (NoVideoAvailableException e) {
            logger.log(Level.INFO, String.format("No video is available for the order %s", order));
        }
        try {
            queue.put(order);
        } catch (InterruptedException e) {

        }
        return order;
    }

    @Override
    public String toString() {
        return "Tablet{" +
                "number=" + number +
                '}';
    }

    public void setQueue(LinkedBlockingQueue<Order> queue) {
        this.queue = queue;
    }
}






























