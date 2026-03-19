package com.javarush.task.task08.task0816;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.*;

/*
Добрая Зинаида и летние каникулы
*/

public class Solution {
    public static Map<String, Date> createMap() throws ParseException {
        DateFormat dateFormat = new SimpleDateFormat("MMMMM d yyyy", Locale.ENGLISH);
        Map<String, Date> map = new HashMap<>();
        map.put("Сталлоне", dateFormat.parse("MAY 1 2012"));

        //напишите тут ваш код
        map.put("Иванов", dateFormat.parse("JUNE 2 2012"));
        map.put("Петров", dateFormat.parse("JULY 3 2011"));
        map.put("Сидоров", dateFormat.parse("AUGUST 4 2010"));
        map.put("Попов", dateFormat.parse("SEPTEMBER 5 2009"));
        map.put("Кузнецов", dateFormat.parse("OCTOBER 6 2008"));
        map.put("Смирнов", dateFormat.parse("NOVEMBER 7 2007"));
        map.put("Васильев", dateFormat.parse("DECEMBER 8 2006"));
        map.put("Соколов", dateFormat.parse("JANUARY 9 2005"));
        map.put("Михайлов", dateFormat.parse("FEBRUARY 10 2004"));
        return map;
    }

    public static void removeAllSummerPeople(Map<String, Date> map) {
        //напишите тут ваш код
        int month;
        Iterator<Map.Entry<String, Date>> iterator = map.entrySet().iterator();
//        for (Map.Entry<String, Date> pair: map.entrySet()) {
//            System.out.println(pair.getKey() + " " + pair.getValue());
//        }
        while (iterator.hasNext()) {
            month = iterator.next().getValue().toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getMonthValue();
            if ((5 < month) && (month < 9)) iterator.remove();
        }
        System.out.println();
        for (Map.Entry<String, Date> pair: map.entrySet()) {
            System.out.println(pair.getKey() + " " + pair.getValue());
        }
    }

    public static void main(String[] args) throws ParseException {
        removeAllSummerPeople(createMap());

    }
}