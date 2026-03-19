package com.javarush.task.task13.task1318;

import java.io.*;

/*
Чтение файла
.\2.JavaCore\src\com\javarush\task\task13\task1318\2.txt
*/

public class Solution {
    public static void main(String[] args) {
        // напишите тут ваш код
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName = null;
        BufferedInputStream bufferedInputStream = null;

        try {
            fileName = reader.readLine();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(fileName));
            //StringReader stringReader = new StringReader(fis);
            while(bufferedInputStream.available() > 0) {
                System.out.print((char)bufferedInputStream.read());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                bufferedInputStream.close();
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    }
}