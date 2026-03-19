package com.javarush.task.task18.task1819;

/*
Объединение файлов

.\2.JavaCore\src\com\javarush\task\task18\task1819\1.txt.txt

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
        }
        byte[] file1Buffer = new byte[0];
        int count1 = 0;
        try (BufferedInputStream bis1 = new BufferedInputStream(new FileInputStream(fileName1))) {
            if (bis1.available() > 0) {
                file1Buffer = new byte[bis1.available()];

                count1 = bis1.read(file1Buffer);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден." + e.getMessage());
            //e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при работе с файлами." + e.getMessage());
            //e.printStackTrace();
        }

        try (BufferedOutputStream bos1 = new BufferedOutputStream(new FileOutputStream(fileName1));
             BufferedInputStream bis2 = new BufferedInputStream(new FileInputStream(fileName2))) {

            byte[] buffer = new byte[1000];
            while (bis2.available() > 0) {
                int count2 = bis2.read(buffer);
                bos1.write(buffer, 0, count2);
            }
            bos1.write(file1Buffer, 0, count1);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден." + e.getMessage());
            //e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при работе с файлами." + e.getMessage());
            //e.printStackTrace();
        }
    }
}