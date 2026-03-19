package com.javarush.task.task28.lecture14.qestion05;

import java.util.Random;

//Класс Product - это задача которую необходимо выполнить
public class Product implements Task {

    private static int counter = -1;

    private Random random = new Random();
    private final String name;

    public Product() {
        counter++;
        name = "Задача №" + counter;
    }

    @Override
    public void execute() {
        System.out.printf("%s, запущена на выполнение нитью %s%n", name, Thread.currentThread().getName());
        try {
            Thread.sleep(random.nextInt(10000));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.printf("%s, выполнена нитью %s%n", name, Thread.currentThread().getName());
    }

    public String getName() {
        return name;
    }
}
