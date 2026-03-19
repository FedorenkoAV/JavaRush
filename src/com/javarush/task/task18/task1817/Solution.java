package com.javarush.task.task18.task1817;

/*
Пробелы

.\2.JavaCore\src\com\javarush\task\task18\task1817\2

*/

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class Solution {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Не задано имя файла.");
            return;
        }
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(args[0]))) {
            long totalCounter = 0;
            long spaceCounter = 0;
            byte[] buffer = new byte[1000];
            while (bis.available() > 0) {
                int count = bis.read(buffer);
                totalCounter += count;
                for (int i = 0; i < count; i++) {
                    if (buffer[i] == 0x20) {
                        spaceCounter++;
                    }
                }
            }
            System.out.println(spaceCounter);
            System.out.println(totalCounter);
            System.out.printf("%.2f %n", (double) spaceCounter / totalCounter * 100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}