package com.javarush.task.task20.task2025;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/*
Алгоритмы-числа
*/

public class Solution2 {

    private static long[][] powerMatrix = new long[10][20];

    //Заполнение матрицы степеней
    static {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 20; j++) {
                powerMatrix[i][j] = (long)Math.pow(i, j);
            }
        }
    }

    public static long[] getNumbers(long N) {
        long[] result = null;
        int[] digitArray = new int[19];
        for (int i = 0; i < 19; i++) {
            digitArray[i] = 9;
        }
        while (digitArray[18] > 0){
            while (digitArray[0] > 0) {
                digitArray[0]--;
            }
            int num = digitArray[1]--;
            for (int j = 0; j < 1; j++) {
                digitArray[j] = num;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        long N = 1000000000L;

        System.out.println("Вычисление по таблице.");
        long a = System.currentTimeMillis();
        System.out.println(Arrays.toString(getNumbers(N)));
        long b = System.currentTimeMillis();
        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
        System.out.println("time = " + (b - a) / 1000);

//        System.out.println("Вычисление последовательным перебором.");
//        a = System.currentTimeMillis();
//        System.out.println(Arrays.toString(getNumbers_1(N)));
//        b = System.currentTimeMillis();
//        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
//        System.out.println("time = " + (b - a) / 1000);

//        System.out.println("Вычисление с сокращениями.");
//        a = System.currentTimeMillis();
//        System.out.println(Arrays.toString(getNumbers_3(N)));
//        b = System.currentTimeMillis();
//        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
//        System.out.println("time = " + (b - a) / 1000);
//
//        System.out.println("Вычисление с сокращениями StreamAPI.");
//        a = System.currentTimeMillis();
//        System.out.println(Arrays.toString(getNumbers_4(N)));
//        b = System.currentTimeMillis();
//        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
//        System.out.println("time = " + (b - a) / 1000);
    }
}






























