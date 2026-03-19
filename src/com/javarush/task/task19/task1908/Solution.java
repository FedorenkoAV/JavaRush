package com.javarush.task.task19.task1908;

import java.io.*;

/*
Выделяем числа
*/

public class Solution {
    public static void main(String[] args) {
        String fileToRead = "";
        String fileToWrite = "";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            fileToRead = br.readLine().trim();
            fileToWrite = br.readLine().trim();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try(BufferedReader reader = new BufferedReader (new FileReader(fileToRead));
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileToWrite))) {
            while(reader.ready()) {
                String line = reader.readLine();
                String[] words = line.split(" ");
                StringBuilder numbersSb = new StringBuilder();
                for (String word : words) {
                    if(isDigit(word)) {
                        numbersSb.append(word).append(" ");
                    }
                }
                writer.write(numbersSb.toString());
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private static boolean isDigit(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}






























