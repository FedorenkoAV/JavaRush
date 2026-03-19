package com.javarush.task.task19.task1921;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/*
Хуан Хуанович
*/

public class Solution {
    public static final List<Person> PEOPLE = new ArrayList<Person>();

    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]))) {
            Calendar calendar = new GregorianCalendar();
            while (reader.ready()) {
                String line = reader.readLine();
                String[] rawData = line.split(" ");
                calendar.set(Calendar.YEAR, Integer.parseInt(rawData[rawData.length - 1]));
                calendar.set(Calendar.MONTH, Integer.parseInt(rawData[rawData.length - 2]) - 1);
                calendar.set(Calendar.DATE, Integer.parseInt(rawData[rawData.length - 3]));
                StringBuilder sbName = new StringBuilder();
                for (int i = 0; i < rawData.length - 3; i++) {
                    sbName.append(rawData[i]).append(" ");
                }
                String name = sbName.toString().trim();
                PEOPLE.add(new Person(name, calendar.getTime()));
            }
        }
//        System.out.println();
    }
}






























