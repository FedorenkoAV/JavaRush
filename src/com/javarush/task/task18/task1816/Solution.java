package com.javarush.task.task18.task1816;

/*
Английские буквы

.\2.JavaCore\src\com\javarush\task\task18\task1816\2

*/

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class Solution {
    public static void main(String[] args) {
        if(args.length < 1) {
            System.out.println("Не задано имя файла.");
            return;
        }
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(args[0]))) {
            long counter = 0;
            while(bis.available() > 0) {
                int currentByte = bis.read() & 0b11011111;
                //currentByte &= 0b11011111;
                if (currentByte > 0x40 && currentByte < 0x5b ) {
                    counter++;
                }
            }
            System.out.println(counter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}