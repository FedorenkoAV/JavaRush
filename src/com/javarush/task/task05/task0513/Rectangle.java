package com.javarush.task.task05.task0513;

/*
Собираем прямоугольник
*/

public class Rectangle {
    //напишите тут ваш код
    int top;
    int left;
    int width;
    int height;

    public void initialize (int top, int left, int width, int heigth) {
        this.top = top;
        this.left = left;
        this.width = width;
        this.height = heigth;
    }

    public void initialize (int top, int left) {
        initialize(top, left, 0, 0);
    }

    public void initialize (int top, int left, int width) {
        initialize(top, left, width, width);
    }

    public void initialize (Rectangle anotherRectangle) {
        this.top = anotherRectangle.top;
        this.left = anotherRectangle.left;
        this.width = anotherRectangle.width;
        this.height = anotherRectangle.height;
    }

    public static void main(String[] args) {

    }
}
