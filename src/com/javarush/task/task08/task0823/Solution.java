package com.javarush.task.task08.task0823;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.regex.Pattern.UNICODE_CHARACTER_CLASS;

/*
Омовение Рамы
*/

public class Solution {
    public static void main(String[] args) throws IOException {
//        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
//        String string = reader.readLine();
        String string = "Мама мыла раму, а Шура - шары.";
        //напишите тут ваш код
        String newString = "";
        String[] strArray = string.split(" ");
        for (String word : strArray) {
            if (word.equals("")) {
                newString = newString.concat(" ");
                continue;
            }
            String firstLetter = word.substring(0, 1).toUpperCase();
            String lastLetters = word.substring(1);
            newString = newString.concat(firstLetter).concat(lastLetters).concat(" ");
        }
        System.out.println(newString);

        Pattern p = Pattern.compile("\\b\\w", UNICODE_CHARACTER_CLASS);
        Matcher m = p.matcher(string);
        StringBuilder result = new StringBuilder(string);
        while (m.find()) {
//            System.out.println("Found [" + m.group() + "] starting at "
//                    + m.start() + " and ending at " + (m.end() - 1));
            result.replace(m.start(), m.end(), result.substring(m.start(), m.end()).toUpperCase());
        }
        System.out.println(result);
    }
}