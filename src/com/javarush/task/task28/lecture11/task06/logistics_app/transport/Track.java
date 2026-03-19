package com.javarush.task.task28.lecture11.task06.logistics_app.transport;

public class Track implements Transport{

    @Override
    public void deliver() {
        System.out.println("Доставка грузовиком по суше.");
    }
}
