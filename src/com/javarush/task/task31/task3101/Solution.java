package com.javarush.task.task31.task3101;

import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.EnumSet;
import java.util.Map;
import java.util.TreeMap;

/* 
Проход по дереву файлов
*/

public class Solution {
    public static void main(String[] args) {
        String path = args[0]; //путь к директории
        String resultFileAbsolutePath = args[1]; //имя (полный путь) существующего файла, который будет содержать результат.

//        String path = "d:\\Temp\\Example\\";
//        String resultFileAbsolutePath = "d:\\Temp\\res.txt";

        File file = new File(path);
        File resultFile = new File(resultFileAbsolutePath);
        File newFile = new File(resultFile.getParent() + "/allFilesContent.txt");
        FileUtils.renameFile(resultFile, newFile);
        try(FileOutputStream output = new FileOutputStream(newFile)) {
            walkFileTree(file, output);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void walkFileTree(File file, FileOutputStream output) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File f : listFiles) {
            if (f.isDirectory()) {
                walkFileTree(f, output);
                continue;
            }
            if (f.length() > 50) {
                continue;
            }
            try (FileInputStream input = new FileInputStream(f)) {
                while (input.available() > 0) {
                    output.write(input.read());
                }
                output.write(10);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
