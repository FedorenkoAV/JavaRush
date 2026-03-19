package com.javarush.task.task08.task0818;

import java.util.*;

/*
Только для богачей
*/

public class Solution {
    public static Map<String, Integer> createMap() {
        //напишите тут ваш код
        Map<String, Integer> map = new HashMap<>();
        map.put("Иванов", 100);
        map.put("Петров", 200);
        map.put("Сидоров", 300);
        map.put("Попов", 400);
        map.put("Кузнецов", 500);
        map.put("Смирнов", 600);
        map.put("Васильев", 700);
        map.put("Соколов", 800);
        map.put("Михайлов", 900);
        map.put("Новиков", 1000);
        return map;
    }

    public static void removeItemFromMap(Map<String, Integer> map) {
        //напишите тут ваш код
//        Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
//        while (iterator.hasNext()) {
//            if (iterator.next().getValue() < 500) iterator.remove();
//        }

//        map.entrySet().removeIf(stringIntegerEntry -> stringIntegerEntry.getValue() < 500);
//
        map.values().removeIf(integer -> integer < 500);

        System.out.println(map);
    }

    public static void main(String[] args) {
        removeItemFromMap(createMap());
    }
}