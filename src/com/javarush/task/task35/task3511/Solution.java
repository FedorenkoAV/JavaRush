package com.javarush.task.task35.task3511;

import java.io.StringWriter;
import java.util.*;

/* 
Wildcards для коллекций
*/

public class Solution {

    public static void main(String[] args) {
        List<Number> list = new ArrayList<>();
        list.add(1);
        list.add(2.0f);
        list.add(3.0d);
        list.add(4L);
        list.add(5);
        System.out.println(sum (list));
        System.out.println(multiply(list));
        List<CharSequence> charSequences = new ArrayList<>();
        charSequences.add(new StringBuilder("abc"));
        charSequences.add(new StringBuffer("def"));
        System.out.println(concat(charSequences));
        List<Collection> objectSet = new ArrayList<>();
        objectSet.add(list);
        objectSet.add(charSequences);
        System.out.println(combine(objectSet));
    }

    public static Double sum(List<? extends Number> list) {
        Double result = 0.0;
        for (int i = 0; i < list.size(); i++) {
            Number numb = (Number) list.get(i);
            result += numb.doubleValue();
        }
        return result;
    }

    public static Double multiply(List<? extends Number> list) {
        Double result = 1.0;
        for (int i = 0; i < list.size(); i++) {
            Number numb = (Number) list.get(i);
            result *= numb.doubleValue();
        }
        return result;
    }

    public static String concat(List<?> list) {
        StringBuilder builder = new StringBuilder();
        for (Object obj : list) {
            builder.append(obj);
        }
        return builder.toString();
    }

    public static List<Collection> combine(List<? extends Collection> list) {
        List<Collection> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Collection collection = (Collection) list.get(i);
            result.addAll(collection);
        }
        return result;
    }
}
