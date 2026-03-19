package com.javarush.task.task15.task1530;

public abstract class DrinkMaker {

    abstract void getRightCup();//выбрать подходящую чашку

    abstract void putIngredient();//положить ингридиенты

    abstract void pour();//залить жидкостью

    public void makeDrink() {
        getRightCup();
        putIngredient();
        pour();
    }
}
