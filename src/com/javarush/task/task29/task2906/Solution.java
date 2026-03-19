package com.javarush.task.task29.task2906;

/*
Особенности автобоксинга - 2
*/

public class Solution {
    public static void main(String[] args) {
        Integer a = getValue(Boolean.TRUE, Boolean.TRUE);   //100 expected
        Integer b = getValue(Boolean.FALSE, Boolean.TRUE);  //200 expected
        Integer c = getValue(Boolean.FALSE, Boolean.FALSE); //null expected

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }

    public static Integer getValue(boolean first, boolean second) {
        /*
         * если оба флага сброшены, данная строчка генерирует NullPointerException.
         * Варианты для правого тернарного оператора — int и null, поэтому результирующий тип Integer.
         * Варианты для левого — int и Integer, поэтому по правилам Java результат — int.
         * Для этого надо совершить unboxing, вызвав intValue, что и выдаёт исключение.
         * https://habr.com/ru/post/201334/
         */
        //return first ? 100 : second ? 200 : null;
        return first ? (Integer) 100 : second ? 200 : null;
    }
}






























