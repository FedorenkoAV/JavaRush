package com.javarush.task.task31.task3110;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//вспомогательный класс, для чтения или записи в консоль
public class ConsoleHelper {

    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    //Статический метод writeMessage(String message) выводит сообщение message в консоль.
    public static void writeMessage(String message) {
        System.out.println(message);
    }

    //Статический метод String readString() считывает строку с консоли.
    public static String readString() throws IOException {
        String readLine = "";
        try {
            readLine = reader.readLine();
        } catch (IOException e) {
            System.out.println("Произошла ошибка при попытке ввода текста. Попробуйте еще раз.");
        }
        return readLine;
    }

    //Статический метод int readInt() возвращает введенное число
    public static int readInt() throws IOException {
        Integer readInt = null;
        try {
            readInt = Integer.valueOf(readString());
        } catch (NumberFormatException e) {
            System.out.println("Произошла ошибка при попытке ввода числа. Попробуйте еще раз.");
        }
        return readInt;
    }
}





























