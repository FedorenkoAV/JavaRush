package com.javarush.task.task18.task1827;

/*
Прайсы
*/

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws Exception {
        if (args.length < 4) {
            return;
        }
        if (!args[0].equals("-c")) {
            return;
        }

        Scanner scanner;
        String fileName;
        scanner = new Scanner(System.in);
        fileName = scanner.nextLine().trim();
//        fileName = "D:/Downloads/Java/project/JavaRushTasks/2.JavaCore/src/com/javarush/task/task18/task1827/1.txt";
        int nextId = 0;
        int currId;
        try (BufferedReader bis = new BufferedReader(new FileReader(fileName))) {
            while (bis.ready()) {
                String line = bis.readLine();
                currId = Integer.parseInt(line.substring(0, 8).trim());
                if (currId > nextId) {
                    nextId = currId;
                }
            }
            nextId++;
        }
        String id = String.valueOf(nextId);
        StringBuilder productName = new StringBuilder();
        for (int i = 1; i < args.length - 2; i++) {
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
        stringBuilder.insert(0, id);
        stringBuilder.insert(8, productName);
        stringBuilder.insert(38, price);
        stringBuilder.insert(46, quantity);
        stringBuilder.setLength(50);
        String newString = stringBuilder.toString();

        try (BufferedWriter bos = new BufferedWriter(new FileWriter(fileName, true))) {
            bos.newLine();
            bos.write(newString);
        }
    }
}












































































