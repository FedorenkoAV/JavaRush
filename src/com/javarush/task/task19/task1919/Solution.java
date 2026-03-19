package com.javarush.task.task19.task1919;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

/*
Считаем зарплаты
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        Map<String, Double> stringDoubleMap = new TreeMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]))) {
            while (reader.ready()) {
                String line = reader.readLine();
                String[] strings = line.split(" ");
                String name = strings[0];
                double val = Double.parseDouble(strings[1]);
                if (stringDoubleMap.containsKey(name)) {
                    val = val + stringDoubleMap.get(name);
                }
                stringDoubleMap.put(name, val);
            }
        }
        stringDoubleMap.forEach((key, val) -> System.out.println(key + " " + val));
//        for (Map.Entry<String, Double> entry : stringDoubleMap.entrySet()) {
//            System.out.println(entry.getKey() + " " + entry.getValue());
//        }
    }
}






























