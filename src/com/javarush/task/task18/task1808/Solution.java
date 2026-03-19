package com.javarush.task.task18.task1808;

/*
Разделение файла

.\2.JavaCore\src\com\javarush\task\task18\task1808\2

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
        String fileName3 = reader.readLine();
        reader.close();
        FileInputStream inputStream1 = new FileInputStream(fileName1);
        FileOutputStream outputStream2 = new FileOutputStream(fileName2);
        FileOutputStream outputStream3 = new FileOutputStream(fileName3);
        int file1Len = inputStream1.available();
        if (file1Len > 0) {
            int file3Len = file1Len / 2;
            int file2Len = file1Len - file3Len;
            byte[] buffer;
            int count;
            buffer = new byte[file2Len];
            count = inputStream1.read(buffer);
            outputStream2.write(buffer, 0, count);
            buffer = new byte[file3Len];
            count = inputStream1.read(buffer);
            outputStream3.write(buffer, 0, count);
        }
        inputStream1.close();
        outputStream2.close();
        outputStream3.close();
    }
}