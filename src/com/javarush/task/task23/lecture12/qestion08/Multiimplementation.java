package com.javarush.task.task23.lecture12.qestion08;

// При использовании конкретных или абстрактных классов
// внутренние классы предоставляют единственный способ
// провести "множественное наследование реализации".

class D {
}

abstract class E {
}

//Класс Z задействует функциональность двух других классов D и E
class Z extends D {
    E makeE() {
        return new E() {
        };
    }
}

public class Multiimplementation {
    static void takesD(D d) {
    } //метод принимающий переменную типа D

    static void takesE(E e) {
    } //метод принимающий переменную типа E

    public static void main(String[] args) {
        Z z = new Z();
        takesD(z);
        takesE(z.makeE());
    }
}