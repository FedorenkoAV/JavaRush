package com.javarush.task.task21.lecture15.qestion10;

public class Main {
    public static void main(String[] args) {
        int i = 10;
        int j = 10;
        int a = i++;
        int b = ++j;
        System.out.printf("i++: i = %d, a = %d%n", i, a);
        System.out.printf("++i: i = %d, a = %d%n", j, b);
    }
}
