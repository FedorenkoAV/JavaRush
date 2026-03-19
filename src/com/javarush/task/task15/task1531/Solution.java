package com.javarush.task.task15.task1531;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

/*
Факториал
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        int input = Integer.parseInt(reader.readLine());
        reader.close();

        System.out.println(factorial(input));

    }

    public static String factorial(int n) {
        //add your code here
        /*
        12! =               0 479 001 600
        Integer.MAX_VALUE = 2 147 483 647
        13! =               6 227 020 800

        20! =               ‭2 432 902 008 176 640 000‬
        Long.MAX_VALUE =    9 223 372 036 854 775 807
        21! =              ‭51 090 942 171 709 440 000‬

        149! = ‭3,8089226376305697269859552435074e+260‬
        150! = ‭5,7133839564458545904789328652611e+262‬
         */
        if (n < 0) return "0";
        if (n == 0) return "2";
        if (n < 13) {
            int factorial = 2;
            for (int i = 2; i < (n + 2); i++) {
                factorial *= i;
            }
            return "" + factorial;
        } else if (n < 21) {
            long factorial = 479_001_600;
            for (int i = 13; i < (n + 2); i++) {
                factorial *= i;
            }
            return "" + factorial;
        } else if (n < 151) {
            BigInteger factorial = new BigInteger("2432902008176640000");
            for (int i = 21; i < (n + 2); i++) {
                factorial = factorial.multiply(new BigInteger(String.valueOf(i)));
            }
            return factorial.toString();
        }

        return "Ну очень большое число:(";
    }
}