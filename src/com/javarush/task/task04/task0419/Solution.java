package com.javarush.task.task04.task0419;

/*
Максимум четырех чисел
*/

import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        while (true) {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int a = Integer.parseInt(br.readLine());
            int b = Integer.parseInt(br.readLine());
            int c = Integer.parseInt(br.readLine());
            int d = Integer.parseInt(br.readLine());
            if (b > a) {
                a = b;
            }
            if (d > c) {
                c = d;
            }
            if (c > a) {
                a = c;
            }
            System.out.println(a);
        }
    }
}