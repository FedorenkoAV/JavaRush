package com.javarush.task.task09.task0930;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

/*
Задача по алгоритмам
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<String> list = new ArrayList<>();
        while (true) {
            String s = reader.readLine();
            if (s == null || s.isEmpty()) {
                break;
            }
            list.add(s);
        }

        String[] array = list.toArray(new String[0]);
//        String[] array = {"Вишня", "1", "Боб", "3", "Яблоко", "22", "0", "Арбуз", "Груша", "5", "Фасоль", "7", "Черешня", "21", "3", "Арбуз"};
        sort(array);

        for (String x : array) {
            System.out.println(x);
        }
    }

    public static void sort(String[] array) {
        // напишите тут ваш код
        ArrayList<String> stringArrayList = new ArrayList<>();
        ArrayList<Integer> integerArrayList = new ArrayList<>();
        for (String s : array) {
            if (isNumber(s)) {
                integerArrayList.add(Integer.parseInt(s));
            } else {
                stringArrayList.add(s);
            }
        }
        String[] strings = stringArrayList.toArray(new String[0]);
        Collections.sort(integerArrayList);
        Collections.reverse(integerArrayList);
        int counter;
        String tmp;
        for(int i = 1; i < strings.length; i++) {
            counter = i;
            while(true) {
                if (isGreaterThan(strings[counter], strings[counter-1])) break;
                tmp = strings[counter];
                strings[counter] = strings[counter - 1];
                strings[counter - 1] = tmp;
                if (counter < 2) break;
                counter--;
            }
        }
        for (int i = 0, j = 0; i < array.length; i++) {
            if (isNumber(array[i])) {
                array[i] = integerArrayList.remove(0).toString();
            }
            else {
                array[i] = strings[j];
                j++;
            }
        }
    }

    // Метод для сравнения строк: 'а' больше чем 'b'
    public static boolean isGreaterThan(String a, String b) {
        return a.compareTo(b) > 0;
    }


    // Переданная строка - это число?
    public static boolean isNumber(String s) {
        if (s.length() == 0) {
            return false;
        }

        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if ((i != 0 && c == '-') // Строка содержит '-'
                    || (!Character.isDigit(c) && c != '-') // или не цифра и не начинается с '-'
                    || (chars.length == 1 && c == '-')) // или одиночный '-'
            {
                return false;
            }
        }
        return true;
    }
}