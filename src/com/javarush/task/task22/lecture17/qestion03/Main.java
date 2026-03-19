package com.javarush.task.task22.lecture17.qestion03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>();
        stringList.add("Мама");
        stringList.add("мыла");
        stringList.add("раму");
        stringList.add("а Шура");
        stringList.add("шары");

        List<String> stringList2 = new ArrayList<>(stringList);

        stringList.sort(Comparator.naturalOrder());
        System.out.println(stringList);

        Collections.sort(stringList2);
        System.out.println(stringList2);
    }
}
