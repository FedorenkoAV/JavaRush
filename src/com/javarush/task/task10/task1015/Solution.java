package com.javarush.task.task10.task1015;

import java.util.ArrayList;

/*
Массив списков строк
*/

public class Solution {
    public static void main(String[] args) {
        ArrayList<String>[] arrayOfStringList = createList();
        printList(arrayOfStringList);
    }

    public static ArrayList<String>[] createList() {
        //напишите тут ваш код
        ArrayList<String>[] arrayOfStringList = new ArrayList[2];
        arrayOfStringList[0] = new ArrayList<>();
        arrayOfStringList[0].add("Мама");
        arrayOfStringList[0].add("Мыла");
        arrayOfStringList[0].add("Раму");
        arrayOfStringList[1] = new ArrayList<>();
        arrayOfStringList[1].add("А");
        arrayOfStringList[1].add("У");
        arrayOfStringList[1].add("Шуры");
        arrayOfStringList[1].add("Шары");
        return arrayOfStringList;
    }

    public static void printList(ArrayList<String>[] arrayOfStringList) {
        for (ArrayList<String> list : arrayOfStringList) {
            for (String s : list) {
                System.out.println(s);
            }
        }
    }
}