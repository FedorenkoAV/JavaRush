package com.javarush.task.task08.task0822;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/*
Минимальное из N чисел
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        List<Integer> integerList = getIntegerList();
        System.out.println(getMinimum(integerList));
    }

    public static int getMinimum(List<Integer> array) {
        // Найти минимум тут
        return Collections.min(array);
    }

    public static List<Integer> getIntegerList() throws IOException {
        // Создать и заполнить список тут
        Scanner scanner = new Scanner(System.in);
        int counter = -1;
        List<Integer> arrayList = new ArrayList<>();
        while (scanner.hasNext()) {
            if (!scanner.hasNextInt()) {
                scanner.next();
                continue;
            }
            if (counter == -1) {
                counter = scanner.nextInt();
                continue;
            }
            arrayList.add(scanner.nextInt());
            counter--;
            if (counter == 0) break;
        }
        return arrayList;
    }
}