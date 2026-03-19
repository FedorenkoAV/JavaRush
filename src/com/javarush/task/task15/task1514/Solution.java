package com.javarush.task.task15.task1514;

import java.util.HashMap;
import java.util.Map;

/*
Статики-2
*/

public class Solution {
    public static Map<Double, String> labels = new HashMap<Double, String>();
    static {
        labels.put(0.0, "Ноль");
        labels.put(1.0, "Один");
        labels.put(2.0, "Два");
        labels.put(3.0, "Три");
        labels.put(4.0, "Четыре");
    }

    public static void main(String[] args) {
        System.out.println(labels);
    }
}