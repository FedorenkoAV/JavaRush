package com.javarush.task.task21.reflectionAPI;

import java.lang.reflect.Constructor;
import java.util.Arrays;

public class CodeAnalyzer {
    public static void analyzeClass(Object o) {
        Class clazz = o.getClass();
        System.out.println("Имя класса: " + clazz);
        System.out.println("Поля класса: " + Arrays.toString(clazz.getDeclaredFields()));
        System.out.println("Родительский класс: " + clazz.getSuperclass());
        System.out.println("Методы класса: " +  Arrays.toString(clazz.getDeclaredMethods()));
        System.out.println("Конструкторы класса: " + Arrays.toString(clazz.getConstructors()));

        Constructor[] constructors = clazz.getConstructors();
        System.out.println("ParameterTypes Конструктора №0: " + Arrays.toString(constructors[0].getParameterTypes()));
        System.out.println("GenericParameterTypes Конструктора №0: " + Arrays.toString(constructors[0].getGenericParameterTypes()));
        clazz.getConstructors()[0].getParameterTypes();
    }

    public static void main(String[] args) {

        analyzeClass(new Cat("Barsik", 6));
    }
}
