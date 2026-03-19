package com.javarush.task.task04.task0428;

/*
Положительное число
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
            int count = 0;

            if (a > 0) count++;
            if (b > 0) count++;
            if (c > 0) count++;
            System.out.println(count);
        }
    }
}