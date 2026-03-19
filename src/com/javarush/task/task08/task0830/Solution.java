package com.javarush.task.task08.task0830;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/*
Задача по алгоритмам
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String[] array = new String[20];
        for (int i = 0; i < array.length; i++) {
            array[i] = reader.readLine();
        }

        sort(array);

        for (String word : array) {
            System.out.println(word);
        }
    }

    public static void sort(String[] array) {
        //напишите тут ваш код
        if (array.length == 1) {
            return;
        }
        String[] leftArray = new String[array.length / 2];

        for (int i = 0; i < leftArray.length; i++) {
            leftArray[i] = array[i];
        }
        Solution.sort(leftArray);
        String[] rightArray = new String[array.length - leftArray.length];
        for (int i = 0; i < rightArray.length; i++) {
            rightArray[i] = array[i + leftArray.length];
        }
        Solution.sort(rightArray);
        for (int i = 0, j = 0, k = 0; k < array.length; k++) {
            if (i == leftArray.length) {
                array[k] = rightArray[j];
                j++;
                continue;
            }
            if (j == rightArray.length) {
                array[k] = leftArray[i];
                i++;
                continue;
            }
            if (isGreaterThan(rightArray[j], leftArray[i])) {
                array[k] = leftArray[i];
                i++;
            } else if (isGreaterThan(leftArray[i], rightArray[j])) {
                array[k] = rightArray[j];
                j++;
            } else {
                array[k] = leftArray[i];
                k++;
                i++;
                array[k] = rightArray[j];
                j++;

            }
        }
    }

    //Метод для сравнения строк: 'а' больше чем 'b'
    public static boolean isGreaterThan(String a, String b) {
        return a.compareTo(b) > 0;
    }
}






























