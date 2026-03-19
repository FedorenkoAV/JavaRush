package com.javarush.task.task26.task2601;

import java.util.Arrays;
import java.util.Comparator;

/*
Почитать в инете про медиану выборки
*/

public class Solution {

    public static void main(String[] args) {
    }

    public static Integer[] sort(Integer[] array) {
        //implement logic here
        Arrays.sort(array, Comparator.naturalOrder());
        int arrayLength = array.length;
        int halfArrayLength = array.length / 2;
        double median;
        if (arrayLength % 2 == 0) {
            median = (array[halfArrayLength] + array[halfArrayLength - 1]) / 2.0;
        } else {
            median = array[halfArrayLength];
        }
        Arrays.sort(array, ((Comparator<Integer>) (o1, o2) -> Double.compare(Math.abs(o1 - median), Math.abs(o2 - median))).thenComparing(Comparator.naturalOrder()));
        return array;
    }
}






























