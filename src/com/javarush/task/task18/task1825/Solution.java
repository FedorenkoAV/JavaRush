package com.javarush.task.task18.task1825;

/*
Собираем файл
*/

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.TreeSet;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner;
        String fileName;
        String newFileName = "";
        TreeSet<String> fileNameSet = new TreeSet<>();
        scanner = new Scanner(System.in);
        while (true) {
            fileName = scanner.nextLine().trim();
            if (fileName.equals("end")) {
                break;
            }
            Path path = Paths.get(fileName);
            if (!Files.exists(path)) {
                System.out.println("Не найден файл " + fileName);
                continue;
            }
            if (!Files.isReadable(path)) {
                System.out.println("Файл не открывается для чтения " + fileName);
                continue;
            }
            if (Files.isDirectory(path)) {
                System.out.println("Это не файл, это папка " + fileName);
                continue;
            }
            if (!fileName.matches(".+[.]part\\d$")) {
                System.out.println("Имя файла должно заканчиваться на [.partN]");
                continue;
            }
            if (fileNameSet.isEmpty()) {
                newFileName = fileName.substring(0, fileName.lastIndexOf('.'));
//                System.out.println("собираем файл: " + newFileName);
            } else {
                if (!newFileName.equals(fileName.substring(0, fileName.lastIndexOf('.')))) {
                    System.out.println("Неправильное имя файла.");
                }
            }
            fileNameSet.add(fileName);
        }

        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(newFileName))) {
            for (String file : fileNameSet) {
                try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file))) {
                    while (bis.available() > 0) {
                        bos.write(bis.read());
                    }
                } catch (FileNotFoundException e) {
                    System.out.println("Не найден файл");
                    e.printStackTrace();
                } catch (IOException e) {
                    System.out.println("Ошибка ввода/вывода");
                    e.printStackTrace();
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Не найден файл");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Ошибка ввода/вывода");
            e.printStackTrace();
        }
    }
}