package com.javarush.task.task19.task1906;

/*
Четные символы
*/

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        String fileName1 = "";
        String fileName2 = "";
        try(BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            fileName1 = reader.readLine();
            fileName2 = reader.readLine();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        try(FileReader fileReader = new FileReader(fileName1);
            FileWriter fileWriter = new FileWriter(fileName2)) {
            boolean even = false;
            while(fileReader.ready()) {
                int symbol = fileReader.read();
                if(even) {
                    fileWriter.write(symbol);
                }
                even = !even;
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

    }
}