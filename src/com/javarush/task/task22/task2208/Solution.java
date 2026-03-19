package com.javarush.task.task22.task2208;

import java.util.LinkedHashMap;
import java.util.Map;

/*
Формируем WHERE
*/

public class Solution {
    public static void main(String[] args) {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("aaa", null);
        map.put(null, "Russia");
        map.put("name", "Ivanov");
        map.put("country", "Ukraine");
        map.put(null, "Russia");
        map.put("street", null);
        map.put("city", "Kiev");
        map.put("age", null);
        map.put(null, "13");
        map.put("", "13");
        map.put("", "");
        map.put("13", "");
        map.put(null, null);
        System.out.println(map);
        System.out.println(getQuery(map));
    }

    public static String getQuery(Map<String, String> params) {
        StringBuilder result = new StringBuilder();
        String loopDelimiter = " and ";
        String delimiter = "";
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null || key == null) {
                continue;
            }
            result.append(delimiter);
            result.append(key).append(" = '").append(value).append("'");
            delimiter = loopDelimiter;
        }
        return result.toString();
    }
}






























