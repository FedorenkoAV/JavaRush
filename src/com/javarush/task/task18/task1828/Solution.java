package com.javarush.task.task18.task1828;

/*
Прайсы 2
*/

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Solution {
    public static void main(String[] args) {
        if (args.length == 0) {
            return;
        }

        if (args[0].equals("-u")) {
            if (args.length < 5) {
                return;
            }
            args[0] = getFileName();
            updateFileLine(args);
        }
        if (args[0].equals("-d")) {
            if (args.length != 2) {
                return;
            }
            args[0] = getFileName();
            deleteFileLine(args);
        }
    }

    private static String getFileName() {
        Scanner scanner;
        String fileName;
        scanner = new Scanner(System.in);
        fileName = scanner.nextLine().trim();
//        fileName = "D:\\Downloads\\Java\\project\\JavaRushTasks\\2.JavaCore\\src\\com\\javarush\\task\\task18\\task1828\\1.txt";
        return fileName;
    }

    private static void updateFileLine(String[] args) {
        StringBuilder productName = new StringBuilder();
        for (int i = 2; i < args.length - 2; i++) {
            productName.append(args[i]).append(" ");
        }
        if (productName.length() > 30) {
            productName.setLength(30);
        }
        String price = args[args.length - 2];
        if (price.length() > 8) {
            price = price.substring(0, 8);
        }
        String quantity = args[args.length - 1];
        StringBuilder stringBuilder = new StringBuilder("                                                  ");
        stringBuilder.insert(0, args[1]);
        stringBuilder.insert(8, productName);
        stringBuilder.insert(38, price);
        stringBuilder.insert(46, quantity);
        stringBuilder.setLength(50);
        String newLine = stringBuilder.toString();
        List<String> fileList = null;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(args[0]))){
            fileList = bufferedReader.lines()
                    .map(line -> line.startsWith(args[1]) ? newLine : line)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(args[0]))){
            if (fileList != null) {
                for (String line : fileList) {
                    bufferedWriter.write(line);
                    bufferedWriter.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deleteFileLine(String[] args) {
        List<String> fileList = null;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(args[0]))){
            fileList = bufferedReader.lines()
                    .filter(line -> !line.startsWith(args[1]))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(args[0]))){
            if (fileList != null) {
                for (String line : fileList) {
                    bufferedWriter.write(line);
                    bufferedWriter.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}






























