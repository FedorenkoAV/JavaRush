package com.javarush.task.task19.task1910;

import java.io.*;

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
                writer.write(line.replaceAll("\\p{Punct}\n", ""));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
