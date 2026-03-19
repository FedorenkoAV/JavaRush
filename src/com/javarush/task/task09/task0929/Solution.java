package com.javarush.task.task09.task0929;

/*
Обогатим код функциональностью!
*/

import java.io.*;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String sourceFileName;
        InputStream fileInputStream = null;
/*
Пути к файлам 1.txt и 2.txt:
.\1.JavaSyntax\src\com\javarush\task\task09\task0929\1.txt
.\1.JavaSyntax\src\com\javarush\task\task09\task0929\2.txt
 */
        for (int i = 0; i < 2; i++) {
            sourceFileName = reader.readLine();
            try {
                fileInputStream = getInputStream(sourceFileName);
                break;
            } catch (IOException e) {
                System.out.println("Файл не существует.");
            }
        }
        String destinationFileName = reader.readLine();
        OutputStream fileOutputStream = getOutputStream(destinationFileName);

        while (fileInputStream.available() > 0) {
            int data = fileInputStream.read();
            fileOutputStream.write(data);
        }

        fileInputStream.close();
        fileOutputStream.close();
    }

    public static InputStream getInputStream(String fileName) throws IOException {
        return new FileInputStream(fileName);
    }

    public static OutputStream getOutputStream(String fileName) throws IOException {
        return new FileOutputStream(fileName);
    }
}