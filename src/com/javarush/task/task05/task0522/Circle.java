package com.javarush.task.task05.task0522;

/*
Максимум конструкторов
*/

public class Circle {
    public double x;
    public double y;
    public double radius;

    //напишите тут ваш код
    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }
    public Circle() {
        this(10, 10, 10);
    }
    public Circle(double x, double y) {
        this(x, y, 0);
    }
    public Circle(Circle anotherCircle) {
        this(anotherCircle.x, anotherCircle.y, anotherCircle.radius);
    }

    public static void main(String[] args) {

    }
}