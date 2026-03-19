package com.javarush.task.task08.task0817;

import java.util.*;

/*
Нам повторы не нужны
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
        map.put("Васильев", "Максим");
        map.put("Соколов", "Александр");
        map.put("Михайлов", "Максим");
        map.put("Новиков", "Матвей");
        return map;
    }

    public static void removeTheFirstNameDuplicates(Map<String, String> map) {
        //напишите тут ваш код
        Iterator<Map.Entry<String, String>> iterator = map.entrySet().iterator();
        String name;
        Set<String> set = new HashSet<>();
        while(iterator.hasNext()) {
            name = iterator.next().getValue();
            if(Collections.frequency(map.values(), name) > 1) {
                set.add(name);
            }
        }
        for (String tmp : set) {
            removeItemFromMapByValue(map, tmp);
        }
    }

    public static void removeItemFromMapByValue(Map<String, String> map, String value) {
        Map<String, String> copy = new HashMap<>(map);
        for (Map.Entry<String, String> pair : copy.entrySet()) {
            if (pair.getValue().equals(value)) {
                map.remove(pair.getKey());
            }
        }
    }

    public static void main(String[] args) {
        removeTheFirstNameDuplicates(createMap());
    }
}