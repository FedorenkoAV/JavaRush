package com.javarush.task.task18.task1818;

/*
Два в одном

.\2.JavaCore\src\com\javarush\task\task18\task1818\1.txt.txt

*/

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        String fileName1 = "";
        String fileName2 = "";
        String fileName3 = "";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            fileName1 = br.readLine();
            fileName2 = br.readLine();
            fileName3 = br.readLine();
        } catch (IOException e) {
            System.out.println("Ошибка ввода вывода при вводе имени файла." + e.getMessage());
            //e.printStackTrace();
        }

        try (BufferedOutputStream bos1 = new BufferedOutputStream(new FileOutputStream(fileName1));
             BufferedInputStream bis2 = new BufferedInputStream(new FileInputStream(fileName2));
             BufferedInputStream bis3 = new BufferedInputStream(new FileInputStream(fileName3))) {

            byte[] buffer = new byte[1000];
            while (bis2.available() > 0) {
                int count = bis2.read(buffer);
                bos1.write(buffer, 0, count);
            }
            while (bis3.available() > 0) {
                int count = bis3.read(buffer);
                bos1.write(buffer, 0, count);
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