package com.javarush.task.task18.task1809;

/*
Реверс файла

.\2.JavaCore\src\com\javarush\task\task18\task1809\2

*/

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class Solution {

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName1 = reader.readLine();
        String fileName2 = reader.readLine();
        reader.close();

        byte[] buffer; //сюда считываем данные
        int count;//реальное количество считаных байт
        FileInputStream inputStream = new FileInputStream(fileName1);
        FileOutputStream outputStream = new FileOutputStream(fileName2);
        if (inputStream.available() > 0) {//если файл пустой, то ничего не делаем
            buffer = new byte[inputStream.available()];
            count = inputStream.read(buffer);// прочитать блок байт в переменную buffer и реальное количество в count
            if (count > 0) {//если ничего не считали, по ничего и не записываем
                byte swapByte;
                for (int i = 0; i < (count / 2); i++) {
                    swapByte = buffer[i];
                    buffer[i] = buffer[count - 1 - i];
                    buffer[count - 1 - i] = swapByte;
                }
                outputStream.write(buffer, 0, count); //записать блок в поток
            }
        }
        inputStream.close(); //закрываем оба потока. Они больше не нужны.
        outputStream.close();
    }
}