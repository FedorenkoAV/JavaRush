package com.javarush.task.task19.task1925;

import java.io.*;
import java.util.Arrays;

/*
Длинные слова
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]));
             BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            StringBuilder resultSB = new StringBuilder();
            while (reader.ready()) {
                String line = reader.readLine();
                Arrays.stream(line.split(" "))
                        .filter(word -> word.length() > 6)
                        .forEach(word -> resultSB.append(word).append(','));
            }
            if(resultSB.length() != 0) {
                resultSB.deleteCharAt(resultSB.length() - 1);
            }
            writer.write(resultSB.toString());
        }
    }
}






























