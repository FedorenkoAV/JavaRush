package com.javarush.task.task08.task0821;

import java.util.HashMap;
import java.util.Map;

/*
Однофамильцы и тёзки
*/

public class Solution {
    public static void main(String[] args) {
        Map<String, String> map = createPeopleMap();
        printPeopleMap(map);
    }

    public static Map<String, String> createPeopleMap() {
        //напишите тут ваш код
        Map<String, String> map = new HashMap<>();
        map.put("Иванов", "Артём");
        map.put("Петров", "Александр");
        map.put("Сидоров", "Максим");
        map.put("Попов", "Александр");
        map.put("Кузнецов", "Александр");
        map.put("Смирнов", "Александр");
        map.put("Васильев", "Кирилл");
        map.put("Соколов", "Александр");
        map.put("Михайлов", "Егор");
        map.put("Петров", "Матвей");

        return map;
    }

    public static void printPeopleMap(Map<String, String> map) {
        for (Map.Entry<String, String> s : map.entrySet()) {
            System.out.println(s.getKey() + " " + s.getValue());
        }
    }
}