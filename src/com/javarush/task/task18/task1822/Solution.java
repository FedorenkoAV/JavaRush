package com.javarush.task.task18.task1822;

/*
Поиск данных внутри файла
*/

//D:\Downloads\Java\project\JavaRushTasks\2.JavaCore\src\com\javarush\task\task18\task1822\1.txt.txt

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Не задан ID");
            return;
        }
        String file = "";
        BufferedReader br = null;
        try {
            System.out.println("Введите имя файла: ");
            br = new BufferedReader(new InputStreamReader(System.in));
            file = br.readLine().trim();
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при вводе имени файла." + e.getMessage());
            return;
        } finally {
            try {
                br.close();
            } catch (IOException e) {
                System.out.println("Ошибка при закрытии канала ввода." + e.getMessage());
            }
        }
        String id0 = args[0];
        BufferedReader bis = null;
        try {
            bis = new BufferedReader(new FileReader(file));
            while (bis.ready()) {
                String line = bis.readLine();
                String[] lineArray = line.split(" ");
                if (id0.equals(lineArray[0])) {
                    System.out.println(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден." + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при работе с файлами." + e.getMessage());
        } finally {
            try {
                bis.close();
            } catch (IOException e) {
                System.out.println("Ошибка при закрытии файла." + e.getMessage());
            }
        }
    }
}