package com.javarush.task.task18.task1820;

/*
Округление чисел

.\2.JavaCore\src\com\javarush\task\task18\task1820\1.txt.txt

*/

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        String fileName1 = "";
        String fileName2 = "";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            fileName1 = br.readLine();
            fileName2 = br.readLine();
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при вводе имени файла." + e.getMessage());
            //e.printStackTrace();
            return;
        }
        byte[] buffer = new byte[1000];
        try (BufferedReader bis1 = new BufferedReader(new FileReader(fileName1));
             BufferedWriter bos2 = new BufferedWriter(new FileWriter(fileName2))) {
            while (bis1.ready()) {
                String line = bis1.readLine();
                String[] numbers = line.split(" ");
                StringBuilder result = new StringBuilder();
                for (String number : numbers) {
                    result.append((Math.round(Double.parseDouble(number)))).append(" ");
                }
                bos2.write(result.toString());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден." + e.getMessage());
            //e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при работе с файлами." + e.getMessage());
            //e.printStackTrace();
        }
    }
}