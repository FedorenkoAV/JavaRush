package com.javarush.task.task23.task2306;

public class Test {
    public static void main(String[] args) {
        OuterClass.StaticInnerClass staticInnerClass = new OuterClass.StaticInnerClass();
        OuterClass outerClass = new OuterClass();
        staticInnerClass.meth();
    }
}
