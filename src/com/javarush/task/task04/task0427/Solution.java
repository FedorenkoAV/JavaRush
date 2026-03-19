package com.javarush.task.task04.task0427;

/*
Описываем числа
*/

import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        while (true) {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String str = br.readLine();
            int len = str.length();
            int num = Integer.parseInt(str);
            int par = num % 2;

            if ((len < 1) || (num == 0)) {

            } else if (len == 1) {
                if (par == 1) System.out.println("нечетное однозначное число");
                else System.out.println("четное однозначное число");
            } else if (len == 2) {
                if (par == 1) System.out.println("нечетное двузначное число");
                else System.out.println("четное двузначное число");
            } else if (len == 3) {
                if (par == 1) System.out.println("нечетное трехзначное число");
                else System.out.println("четное трехзначное число");
            } else {

            }
        }

    }
}