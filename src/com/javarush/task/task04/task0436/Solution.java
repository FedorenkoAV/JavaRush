package com.javarush.task.task04.task0436;

/*
Рисуем прямоугольник
*/

import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int m1 = Integer.parseInt(br.readLine());
        for (; n > 0; n--) {
            for (int i = m1; i > 0; i--) {
                System.out.print("8");
            }
            System.out.println();
        }

    }
}