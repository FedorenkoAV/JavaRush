package com.javarush.task.task04.task0420;

/*
Сортировка трех чисел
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
            if ((a > b) && (a >= c)) {
                System.out.print(a + " ");
                if (b > c) {
                    System.out.println(b + " " + c);
                } else {
                    System.out.println(c + " " + b);
                }
            }
            if ((b >= a) && (b > c)) {
                System.out.print(b + " ");
                if (a > c) {
                    System.out.println(a + " " + c);
                } else {
                    System.out.println(c + " " + a);
                }
            }
            if ((c >= b) && (c > a)) {
                System.out.print(c + " ");
                if (b > a) {
                    System.out.println(b + " " + a);
                } else {
                    System.out.println(a + " " + b);
                }
            }
            if ((a == b) && (a == c)) {
                System.out.println(a + " " + b + " " + c);
            }

        }

    }
}