package com.javarush.task.task15.task1519;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
Разные методы для разных типов
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        //напиште тут ваш код
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String stringLine;
        int integerNumber;
        while (true) {
            stringLine = reader.readLine();
            if (stringLine.equals("exit")) {
                break;
            }
            try {
                if (stringLine.contains(".")) {
                    print(Double.parseDouble(stringLine));
                    continue;
                }
                integerNumber = Integer.parseInt(stringLine);
                if (integerNumber > 0 && integerNumber < 128) {
                    print((short) integerNumber);
                } else {
                    print(integerNumber);
                }
            } catch (NumberFormatException e) {
                print(stringLine);
            }
        }
    }

    public static void print(Double value) {
        System.out.println("Это тип Double, значение " + value);
    }

    public static void print(String value) {
        System.out.println("Это тип String, значение " + value);
    }

    public static void print(short value) {
        System.out.println("Это тип short, значение " + value);
    }

    public static void print(Integer value) {
        System.out.println("Это тип Integer, значение " + value);
    }
}