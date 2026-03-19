package com.javarush.task.task19.task1920;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.TreeMap;

public class Solution2 {
    public static void main(String[] args) throws IOException {
        Map<String, Double> stringDoubleMap = new TreeMap<>();
        double maxVal = Double.MIN_VALUE;
        Files.lines(Paths.get(args[0]))

        ;
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]))) {
            while (reader.ready()) {
                String line = reader.readLine();
                String[] strings = line.split(" ");
                String name = strings[0];
                Double val = Double.parseDouble(strings[1]);
                if (stringDoubleMap.containsKey(name)) {
                    val = val + stringDoubleMap.get(name);
                }
                stringDoubleMap.put(name, val);
                if (val.compareTo(maxVal) > 0) {
                    maxVal = val;
                }
            }
        }
        double finalMaxVal = maxVal;
        stringDoubleMap.forEach((key, val) -> {
            if (val.compareTo(finalMaxVal) == 0) {
                System.out.println(key);
            }
        });
//        for (Map.Entry<String, Double> entry : stringDoubleMap.entrySet()) {
//            System.out.println(entry.getKey() + " " + entry.getValue());
//
    }
}
