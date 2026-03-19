package com.javarush.task.task18.task1803;

/*
Самые частые байты

.\2.JavaCore\src\com\javarush\task\task18\task1803\2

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
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName));
        int[] array = new int[256];
        while(bis.available() > 0) {
            array[bis.read()]++;
        }
        bis.close();
        int maxFreq = 0;
        for (int freq : array) {
            if (freq > maxFreq) {
                maxFreq = freq;
            }
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == maxFreq) {
                System.out.print( i + " ");
            }
        }
    }
}