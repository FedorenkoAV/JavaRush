package com.javarush.task.task20.task2023;

/*
Делаем правильный вывод
Почему при смене модификатора method1() на private, начинает вызываться method1() класса А вместо method1() класса С?
Потому что в таком случае method1() класса С это не переопределение method1() класса А (private методы нельзя переопределить).
А раз наследник (С) не переопределяет метод родителя (А), то вызывается родительский метод
*/

public class Solution {
    public static void main(String[] s) {
        A a = new C();
        a.method2();
    }

    public static class A {
        private void method1() {
            System.out.println("A class, method1");
        }

        public void method2() {
            System.out.println("A class, method2");
            method1();
        }
    }

    public static class B extends A {
        private void method1() {
            super.method2();
            System.out.println("B class, method1");
        }

        public void method2() {
            System.out.println("B class, method2");
        }
    }

    public static class C extends B {
        public void method1() {
            System.out.println("C class, method1");
        }

        public void method2() {
            System.out.println("C class, method2");
            super.method1();
        }
    }
}






























