package com.javarush.task.task19.task1923;

import java.io.*;
import java.util.Arrays;

/*
Слова с цифрами
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]));
             BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            StringBuilder resultSB = new StringBuilder();
            while (reader.ready()) {
                String line = reader.readLine();
                String[] words = line.split(" ");
                for (String word : words) {
                    if(word.matches(".*\\d+.*")) {
                        resultSB.append(word + " ");
                    }
                }
//                Arrays.stream(line.split(" "))
//                        .filter(word -> word.matches(".*\d+.*"))
//                        .forEach(word -> {
//                            try {
//                                writer.write(word + " ");
//                            } catch (IOException e) {
//                                e.printStackTrace();
//                            }
//                        });
//                writer.newLine();
            }
            writer.write(resultSB.toString().trim());
        }
    }
}






























