package com.javarush.task.task27.task2712.statistic.event;

import com.javarush.task.task27.task2712.kitchen.Dish;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class CookedOrderEventDataRow implements EventDataRow {

    private Date currentDate;

    private String tabletName;// - имя планшета
    private String cookName;// - имя повара
    private int cookingTimeSeconds;// - время приготовления заказа в секундах
    private List<Dish> cookingDishes;// - список блюд для приготовления

    public CookedOrderEventDataRow(String tabletName, String cookName, int cookingTimeSeconds, List<Dish> cookingDishes) {

//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        Random random = new Random();
//        calendar.set(Calendar.DATE, random.nextInt(27) + 1);
//        currentDate = calendar.getTime();
        currentDate = new Date();
        this.tabletName = tabletName;
        this.cookName = cookName;
        this.cookingTimeSeconds = cookingTimeSeconds;
        this.cookingDishes = cookingDishes;
    }

    @Override
    public EventType getType() {
        return EventType.COOKED_ORDER;
    }

    @Override
    public Date getDate() {
        return currentDate;
    }

    @Override
    public int getTime() {
        return cookingTimeSeconds;
    }

    public String getCookName() {
        return cookName;
    }
}





























