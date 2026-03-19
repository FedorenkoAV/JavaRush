package com.javarush.task.task04.task0417;

/*
Существует ли пара?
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
            if ((a == b) && (a == c)) {
                System.out.println(a + " " + b + " " + c);
            } else if ((a == b) || (a == c)) {
                System.out.println(a + " " + a);
            } else if ((b == a) || (b == c)) {
                System.out.println(b + " " + b);
            } else if ((c == a) || (c == b)) {
                System.out.println(c + " " + c);
            }
        }
    }
}