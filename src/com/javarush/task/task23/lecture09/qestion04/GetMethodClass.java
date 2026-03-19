package com.javarush.task.task23.lecture09.qestion04;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/*Класс, получающий список методов объекта*/
public class GetMethodClass {
    static void getMethods(Object target) {
        Class clazz = target.getClass();
        Method[] methods = clazz.getDeclaredMethods();
        for (Method m : methods) {
            System.out.println(Modifier.toString(m.getModifiers()) + " " + m.getName());
        }
    }

    public static void main(String[] args) {
        getMethods(new SomeClassWithMethods());
    }
}