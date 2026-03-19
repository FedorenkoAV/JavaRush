package com.javarush.task.task18.task1821;

/*
Встречаемость символов
*/

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Solution {
    public static void main(String[] args) {
        int[] chars = new int[256];
        try (BufferedReader bis = new BufferedReader(new FileReader(args[0]))) {
            while (bis.ready()) {
                int line = bis.read();
                chars[line]++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден." + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при работе с файлами." + e.getMessage());
        }
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != 0) {
                System.out.println((char) i + " " + chars[i]);
            }
        }
    }
}