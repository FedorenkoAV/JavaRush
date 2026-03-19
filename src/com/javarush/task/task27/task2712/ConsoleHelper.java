package com.javarush.task.task27.task2712;

import com.javarush.task.task27.task2712.kitchen.Dish;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ConsoleHelper {

    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    //Статический метод writeMessage(String message) выводит сообщение message в консоль.
    public static void writeMessage(String message) {
        System.out.println(message);
    }

    //Статический метод String readString() считывает строку с консоли.
    public static String readString() throws IOException {
        String readLine = "";
        while (readLine.isEmpty()) {
            readLine = reader.readLine();
        }
        return readLine;
    }

    //просит пользователя выбрать блюдо и добавляет его в список
    public static List<Dish> getAllDishesForOrder() throws IOException {
        List<Dish> dishes = new ArrayList<>();
        writeMessage("Список всех блюд:");
        writeMessage(Dish.allDishesToString());
        String inputString;
        while (true) {
            writeMessage("Введите название блюда:");
            inputString = readString();
            if (inputString.equals("exit")) {
                break;
            }
            try {
                Dish dish = Dish.valueOf(inputString);
                dishes.add(dish);
            } catch (IllegalArgumentException e) {
                writeMessage("Такого блюда нет");
            }
        }
//        Random random1 = new Random();
//        Random random2 = new Random();
//        int i1 = random1.nextInt(10) + 1;
//        for (int i = 0; i < i1; i++) {
//            dishes.add(Dish.values()[random2.nextInt(Dish.values().length)]);
//        }
        return dishes;
    }
}






























