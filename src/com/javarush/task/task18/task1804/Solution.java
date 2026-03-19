package com.javarush.task.task18.task1804;

/*
Самые редкие байты

.\2.JavaCore\src\com\javarush\task\task18\task1804\2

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
        int minFreq = Integer.MAX_VALUE;
        for (int freq : array) {
            if (freq != 0 && freq < minFreq) {//если частота повторений не равна нулю и частота повторений меньше минимальной
                minFreq = freq;
            }
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == minFreq) {
                System.out.print(i + " ");
            }
        }
    }
}