package com.javarush.task.task13.task1326;

/*
Сортировка четных чисел из файла
.\2.JavaCore\src\com\javarush\task\task13\task1326\2.txt
*/

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Predicate;

public class Solution {
    public static void main(String[] args) throws IOException {
        // напишите тут ваш код
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<Integer> integerArrayList = new ArrayList<>();
        String fileName = reader.readLine();
        reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName)));
        String str;
        while ((str = reader.readLine()) != null) {
            integerArrayList.add(Integer.parseInt(str));
        }
        reader.close();
        integerArrayList.removeIf(new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer % 2 != 0;
            }
        });
        Collections.sort(integerArrayList, Comparator.naturalOrder());
        for (Integer integer : integerArrayList) {
            System.out.println(integer);
        }
    }
}