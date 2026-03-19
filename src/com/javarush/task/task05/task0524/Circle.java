package com.javarush.task.task05.task0524;

/*
Основа колеса
*/

import java.util.stream.Stream;

public class Circle {
    public double x;
    public double y;
    public double r;

    //напишите тут ваш код
    public Circle (double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    public static void main(String[] args) {

        Stream<Integer> numStream = Stream.of(10, 20, 30);
        numStream.map(n -> n + 10).peek(s -> System.out.print(s));
        numStream.forEach(s -> System.out.println(s));



    }
}