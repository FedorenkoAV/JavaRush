package com.javarush.task.task04.task0416;

/*
Переходим дорогу вслепую
*/

import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        while (true) {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            double min = Double.parseDouble(br.readLine());
            min %= 5.0;
//            System.out.println(min);
            if ((min >= 0.0) && (min < 3.0)) {
                System.out.println("зелёный");
            } else if ((min >= 3.0) && (min < 4.0)) {
                System.out.println("жёлтый");
            } else if ((min >= 4.0) && (min < 5.0)) {
                System.out.println("красный");
            }
        }

    }
}