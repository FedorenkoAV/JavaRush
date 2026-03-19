package com.javarush.task.task23.lecture09.qestion01;

import java.util.Arrays;

public class NumberSort {
    public static void main(String[] args) {
        int[] numbers = {1,9,2,8,3,7,4,6,5,0};
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
        Arrays.sort(numbers);
        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}
