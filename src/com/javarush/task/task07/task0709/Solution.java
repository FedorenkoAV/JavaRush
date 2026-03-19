package com.javarush.task.task07.task0709;

import java.util.*;
import java.io.*;

/*
Выражаемся покороче
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        ArrayList<String> strings = new ArrayList<>();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for (int i = 0; i < 5; i++) {
            strings.add(br.readLine());
        }
        //for (String str: strings) System.out.println(str);
        ArrayList<String> minStr = new ArrayList<>();
        minStr.add(strings.get(0));
        for (int i = 1; i < strings.size(); i++) {
            if (minStr.get(0).length() > strings.get(i).length()) {
                minStr.clear();
                minStr.add(strings.get(i));
            } else if (minStr.get(0).length() == strings.get(i).length()) {
                minStr.add(strings.get(i));
            }
        }
        for (String str : minStr) {
            System.out.println(str);
        }

    }
}