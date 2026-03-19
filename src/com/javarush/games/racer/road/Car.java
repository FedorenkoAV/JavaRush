package com.javarush.games.racer.road;

//класс Car для представления машин разных типов на игровом поле
public class Car extends RoadObject{

    public Car(RoadObjectType type, int x, int y) {
        super(type, x, y);
        speed = 1;//все машины будут двигаться со скоростью 1
    }
}
