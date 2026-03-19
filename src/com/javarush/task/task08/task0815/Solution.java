package com.javarush.task.task08.task0815;

import java.util.*;

/*
Перепись населения
*/

public class Solution {
    public static Map<String, String> createMap() {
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
        map.put("Новиков", "Матвей");
//        System.out.println(map.size());
        return map;
    }

    public static int getCountTheSameFirstName(Map<String, String> map, String name) {
        //напишите тут ваш код
        Collection<String> names = map.values();
        Iterator<String> iterator = names.iterator();
        int counter = 0;
        while (iterator.hasNext()) {
            if (iterator.next().equals(name)) counter++;
        }
//        System.out.println(name + ": " + counter);
        counter = Collections.frequency(map.values(), name);
//        System.out.println(name + ": " + counter);
        return counter;
    }

    public static int getCountTheSameLastName(Map<String, String> map, String lastName) {
        //напишите тут ваш код
        Collection<String> lastNames = map.keySet();
        Iterator<String> iterator = lastNames.iterator();
        int counter = 0;
        while (iterator.hasNext()) {
            if (iterator.next().equals(lastName)) counter++;
        }
//        System.out.println(lastName + ": " + counter);
        counter = Collections.frequency(map.keySet(), lastName);
//        System.out.println(lastName + ": " + counter);
        return counter;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMap();
        getCountTheSameFirstName(map, "Александр");
        getCountTheSameLastName(map, "Иванов");
    }
}