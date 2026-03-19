package com.javarush.task.task09.task0927;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
Десять котов
*/

public class Solution {
    public static void main(String[] args) {
        Map<String, Cat> map = createMap();
        Set<Cat> set = convertMapToSet(map);
        printCatSet(set);
    }

    public static Map<String, Cat> createMap() {
        //напишите тут ваш код
        Map<String, Cat> map = new HashMap<String, Cat>();
        map.put("Вася", new Cat("Вася"));
        map.put("Мурка", new Cat("Мурка"));
        map.put("Мурзик", new Cat("Мурзик"));
        map.put("Барсик", new Cat("Барсик"));
        map.put("Бегемот", new Cat("Бегемот"));
        map.put("Шкет", new Cat("Шкет"));
        map.put("Маркиз", new Cat("Маркиз"));
        map.put("Ниндзя", new Cat("Ниндзя"));
        map.put("Матроскин", new Cat("Матроскин"));
        map.put("Рыжик", new Cat("Рыжик"));
        return map;
    }

    public static Set<Cat> convertMapToSet(Map<String, Cat> map) {
        //напишите тут ваш код
        Set<Cat> cats = new HashSet<>();
        for (Map.Entry<String, Cat> entry : map.entrySet()) {
            cats.add(entry.getValue());
        }
        return cats;
    }

    public static void printCatSet(Set<Cat> set) {
        for (Cat cat : set) {
            System.out.println(cat);
        }
    }

    public static class Cat {
        private String name;

        public Cat(String name) {
            this.name = name;
        }

        public String toString() {
            return "Cat " + this.name;
        }
    }
}