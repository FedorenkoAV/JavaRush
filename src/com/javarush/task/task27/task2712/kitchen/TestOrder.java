package com.javarush.task.task27.task2712.kitchen;

import com.javarush.task.task27.task2712.Tablet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class TestOrder extends Order {
    public TestOrder(Tablet tablet) throws IOException {
        super(tablet);
    }

    @Override
    protected void initDishes() {
        dishes = new ArrayList<>();
        Random random1 = new Random();
        Random random2 = new Random();
        int i1 = random1.nextInt(10) + 1;
        for (int i = 0; i < i1; i++) {
            dishes.add(Dish.values()[random2.nextInt(Dish.values().length)]);
        }
    }
}





























