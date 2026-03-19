package com.javarush.task.task25.task2502;

import java.util.ArrayList;
import java.util.List;

/*
Машину на СТО не повезем!
*/

public class Solution {
    public static enum Wheel {
        FRONT_LEFT,
        FRONT_RIGHT,
        BACK_LEFT,
        BACK_RIGHT
    }

    public static class Car {
        protected List<Wheel> wheels;

        public Car() {
            //init wheels here
            String[] wheelArr = loadWheelNamesFromDB();
            if (wheelArr.length != 4) {
                throw new IllegalArgumentException();
            }
            wheels = new ArrayList<>();
            for (String wheel : wheelArr) {
                wheels.add(Wheel.valueOf(wheel));
            }
        }

        protected String[] loadWheelNamesFromDB() {
            //this method returns mock data
            return new String[]{"FRONT_LEFT", "FRONT_RIGHT", "BACK_LEFT", "BACK_RIGHT"};
        }
    }

    public static void main(String[] args) {
        try {
            Car car = new Car();
        } catch (IllegalArgumentException ex) {
            System.out.println("Что-то не то с колесами, это не машина!");
        }

    }
}






























