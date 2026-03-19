package com.javarush.task.task09.task0918;

/*
Все свои, даже исключения
*/

import java.io.IOException;
import java.nio.file.NoSuchFileException;

public class Solution {
    public static void main(String[] args) {
    }

    static class MyException extends ArithmeticException{
    }

    static class MyException2 extends NullPointerException{
    }

    static class MyException3 extends NoSuchFileException {
        public MyException3(String file) {
            super(file);
        }
    }

    static class MyException4 extends IOException {
    }
}