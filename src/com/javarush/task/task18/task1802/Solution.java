package com.javarush.task.task18.task1802;

/*
Минимальный байт

.\2.JavaCore\src\com\javarush\task\task18\task1802\2

*/

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName = reader.readLine();
        reader.close();
        //FileInputStream fis = new FileInputStream(fileName);
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName));
        int min = 256;
        int currentByte;
        while(bis.available() > 0) {
            currentByte = bis.read();
            if (min > currentByte) {
                min = currentByte;
            }
        }
        System.out.println(min);
        bis.close();
    }
}