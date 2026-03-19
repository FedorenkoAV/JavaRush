package com.javarush.task.task32.task3210;

import java.io.IOException;
import java.io.RandomAccessFile;

/* 
Используем RandomAccessFile
*/

public class Solution {
    public static void main(String... args) {
//        args = new String[3];
//        args[0] = "d:\\Temp\\a.txt";
//        args[1] = "13";
//        args[2] = "1234567899";
        try (RandomAccessFile raf = new RandomAccessFile(args[0], "rw")) {
//            long number = Math.min(Long.parseLong(args[1]), raf.length());
            raf.seek(Long.parseLong(args[1]));
            byte [] b = new byte[args[2].length()];
            raf.read(b, 0, b.length);
            String readedString = new String(b);
            raf.seek(raf.length());
            if(args[2].equals(readedString)) {
                raf.write("true".getBytes());
            } else {
                raf.write("false".getBytes());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
