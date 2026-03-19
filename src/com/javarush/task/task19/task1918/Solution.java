package com.javarush.task.task19.task1918;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
Знакомство с тегами
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        String fileName;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            fileName = reader.readLine();
        }
        String tag = args[0];
        StringBuilder stringBuilder;
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            stringBuilder = new StringBuilder();
            String line;
            String ls = System.getProperty("line.separator");
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
                stringBuilder.append(ls);
            }
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }
        String text = stringBuilder.toString();
        tagSearch(text, tag);
    }

    public static void tagSearch(String text, String tag) {
        int counter = 0;
        int nextIndex = text.indexOf(tag);

        int beginIndex = nextIndex;
        int endIndex = nextIndex;
        boolean latch = false;
        while (nextIndex != -1) {
            if (text.charAt(nextIndex - 1) == '/') {
                counter--;
                if (counter == 0) {
                    endIndex = nextIndex;
                }
            } else if (text.charAt(nextIndex - 1) == '<') {
                counter++;
                latch = true;
                if (counter == 1) {
                    beginIndex = nextIndex;
                }
            }

            if (counter == 0 && latch) {
                System.out.println("<" + text.substring(beginIndex, endIndex) + tag + ">");
                latch = false;
                tagSearch(text.substring(beginIndex + 1, endIndex), tag);
            }
            nextIndex = text.indexOf(tag, nextIndex + 1);
        }
    }
}






























