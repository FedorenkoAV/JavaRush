package com.javarush.task.task04.task0424;

/*
Три числа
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
            if ((a == b) && (a != c)) System.out.println("3");
            else if ((a == c) && (a != b)) System.out.println("2");
            else if ((c == b) && (a != c)) System.out.println("1");
        }

    }
}