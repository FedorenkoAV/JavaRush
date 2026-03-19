package com.javarush.task.task22.lecture14.qestion01;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] stringArray = {"Мама", "мыла", "раму", "а Шура", "шары"};
        System.out.println(Arrays.toString(stringArray));
        Arrays.sort(stringArray);
        System.out.println(Arrays.toString(stringArray));
    }
}
