package com.javarush.task.task13.task1319;

/*
Писатель в файл с консоли
.\2.JavaCore\src\com\javarush\task\task13\task1319\2.txt
*/

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        // напишите тут ваш код
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        BufferedWriter bufferedWriter = null;
        try {
            fileName = reader.readLine();
            bufferedWriter = new BufferedWriter(new FileWriter(fileName));
            String stringToWrite;
            do {
                stringToWrite = reader.readLine();
                bufferedWriter.write(stringToWrite);
                bufferedWriter.newLine();
            } while (!stringToWrite.equals("exit"));
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                assert bufferedWriter != null;
                bufferedWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}