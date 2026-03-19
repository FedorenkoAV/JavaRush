package com.javarush.task.task22.task2202;

/*
Найти подстроку
*/

import java.util.StringJoiner;

public class Solution {
    public static void main(String[] args) throws TooShortStringException {
        System.out.println(getPartOfString("JavaRush - лучший сервис обучения Java."));
//        System.out.println(getPartOfString("Амиго и Диего лучшие друзья!"));
//        System.out.println(getPartOfString("JavaRush - лучший сервис обучения Java. Амиго и Диего лучшие друзья!"));
//        System.out.println(getPartOfString(""));
//        System.out.println(getPartOfString(null));

    }

    public static String getPartOfString(String string) throws TooShortStringException {
        int numberOfStartDelimiter = 1;
        int numberOfEndDelimiter = 5;
        String delimiter = " ";
        if (string == null) {
            throw new TooShortStringException();
        }
        String[] strings = string.split(delimiter, numberOfEndDelimiter + 1);
        if (strings.length < numberOfEndDelimiter) {
            throw new TooShortStringException();
        }
        StringJoiner stringJoiner = new StringJoiner(delimiter);
        for (int i = numberOfStartDelimiter; i < numberOfEndDelimiter; i++) {
            stringJoiner.add(strings[i]);
        }
        return stringJoiner.toString();
//        StringBuilder stringBuilder = new StringBuilder();
//        for (int i = numberOfStartDelimiter; i < numberOfEndDelimiter; i++) {
//            stringBuilder.append(strings[i]).append(" ");
//        }
//        return stringBuilder.toString().trim();
    }

    public static class TooShortStringException extends RuntimeException {
    }
}






























