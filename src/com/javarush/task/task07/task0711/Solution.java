package com.javarush.task.task07.task0711;

/*
Удалить и вставить
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        ArrayList<String> strings = new ArrayList<>();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for (int i = 0; i < 5; i++) {
            strings.add(br.readLine());
        }
        String str;
        for (int i = 0; i < 13 ; i++) {
            str = strings.get(strings.size() - 1);
            strings.remove(strings.size() - 1);
            strings.add(0, str);
        }

        for (String string : strings) {
            System.out.println(string);
        }
    }
}