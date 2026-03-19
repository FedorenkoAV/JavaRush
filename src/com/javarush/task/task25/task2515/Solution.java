package com.javarush.task.task25.task2515;

import java.nio.charset.Charset;

public class Solution {
    public static void main(String[] args) {
        int x;
        x = 5;
        System.out.println(--x + x--);
        x = 5;
        System.out.println(x-- + --x);
        x = 5;
        System.out.println(++x - x++);
        x = 5;
        System.out.println(x++ - ++x);
        String charset = Charset.defaultCharset().name();
        System.out.println(charset);
    }
}