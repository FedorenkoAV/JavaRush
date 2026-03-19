package com.javarush.task.task08.task0814;

import java.util.*;
import java.util.function.Predicate;

/*
Больше 10? Вы нам не подходите
*/

public class Solution {
    public static Set<Integer> createSet() {
        // напишите тут ваш код
        Set<Integer> integerSet = new LinkedHashSet<>();
        integerSet.add(1);
        integerSet.add(2);
        integerSet.add(3);
        integerSet.add(4);
        integerSet.add(5);
        integerSet.add(6);
        integerSet.add(7);
        integerSet.add(8);
        integerSet.add(9);
        integerSet.add(10);
        integerSet.add(11);
        integerSet.add(12);
        integerSet.add(13);
        integerSet.add(127);
        integerSet.add(128);
        integerSet.add(129);
        integerSet.add(130);
        integerSet.add(101);
        integerSet.add(103);
        integerSet.add(200);
        return integerSet;
    }

    public static Set<Integer> removeAllNumbersGreaterThan10(Set<Integer> set) {
        // напишите тут ваш код
        for (Integer integer : set) {
            System.out.print(integer + " ");
        }
        System.out.println();

        /*
        Через итератор:
        Запрашиваем у нашего множества set итератор и заносим его в переменную iterator
        В цикле, до тех пор пока у итератора есть следующее значение
        Если оно больше 10, то удаляем его.
         */
//        Iterator<Integer> iterator = set.iterator();
//        while(iterator.hasNext()) {
//            if (iterator.next() > 10) iterator.remove();
//        }

        /*
        Через метод removeIf():
        Создаем перемнную predicate, реализующую (implements) ИНТЕРФЕЙС Predicate через АНОНИМНЫЙ класс.
        В этом интерфейсе необходимо реализовать метод boolean test(Integer integer),
        который в данном случае сравнивает входящее число с 10 и выдает true или false
         */
        Predicate<Integer> predicate = new Predicate<Integer>() { //
            @Override
            public boolean test(Integer integer) {
                return integer > 10;
            }
        };
        set.removeIf(predicate);

        /*
        Через метод removeIf() с лямбда выражением:
        Тоже самое что и выше, только через лямбда выражение
         */
//        set.removeIf(integer -> integer > 10);


        for (Integer integer : set) {
            System.out.print(integer + " ");
        }
        System.out.println();
        return set;
    }

    public static void main(String[] args) {
        removeAllNumbersGreaterThan10(createSet());
    }
}