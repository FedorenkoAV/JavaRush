package com.javarush.task.task05.task0507;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/*
Среднее арифметическое
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double num;
        double sum = 0;
        int count = 0;

        while (true) {
            num = Integer.parseInt(br.readLine());
            if (num == -1) break;
            sum += num;
            count++;
        }
        double average;
        average = sum / count;
        System.out.println(average);
    }
}