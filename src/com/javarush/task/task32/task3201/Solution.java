package com.javarush.task.task32.task3201;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* 
Запись в существующий файл
*/

public class Solution {
    public static void main(String... args) {
//        args = new String[3];
//        args[0] = "d:\\Temp\\a.txt";
//        args[1] = "37";
//        args[2] = "Привет мир!!!";
        try (RandomAccessFile raf = new RandomAccessFile(args[0], "rw")) {
            long number = Math.min(Long.parseLong(args[1]), raf.length());
            raf.seek(number);
            raf.write(args[2].getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
