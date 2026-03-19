package com.javarush.task.task18.task1823;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
Нити и байты
*/

public class Solution {
    public static Map<String, Integer> resultMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner;
        String fileName;
        scanner = new Scanner(System.in);
        while (true) {
            fileName = scanner.nextLine();
            if (fileName.equals("exit")) {
                break;
            }
            new ReadThread(fileName).start();
        }
        //System.out.println(resultMap);
    }

    public static class ReadThread extends Thread {

        String fileName;

        public ReadThread(String fileName) {
            //implement constructor body
            this.fileName = fileName;
        }
        // implement file reading here - реализуйте чтение из файла тут

        @Override
        public void run() {
            int[] bytes = new int[256];
            try (BufferedReader bis = new BufferedReader(new FileReader(fileName))) {
                while (bis.ready()) {
                    int b = bis.read();
                    bytes[b]++;
                }
            } catch (FileNotFoundException e) {
                System.out.println("Файл не найден." + e.getMessage());
            } catch (IOException e) {
                System.out.println("Ошибка ввода вывода при работе с файлами." + e.getMessage());
            }
            int maxValue = 0;
            int index = 0;
            for (int i = 0; i < bytes.length; i++) {
                if (bytes[i] > maxValue) {
                    index = i;
                    maxValue = bytes[i];
                }
            }
            resultMap.put(fileName, index);
        }
    }
}