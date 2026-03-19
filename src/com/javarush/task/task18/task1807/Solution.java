package com.javarush.task.task18.task1807;

/*
Подсчет запятых

.\2.JavaCore\src\com\javarush\task\task18\task1807\2

*/

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName = reader.readLine();
        reader.close();
        FileInputStream inputStream = new FileInputStream(fileName);
        int commaCount = 0;
        int currentByte;
        while (inputStream.available() > 0) {
            currentByte = inputStream.read();
            if(currentByte == (byte)',') {
                commaCount++;
            }
        }
        inputStream.close();
        System.out.println(commaCount);
    }
}