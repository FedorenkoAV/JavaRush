package com.javarush.task.task32.lecture14.qestion02;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RandomAccessFile randomAccessFile = null;
        try {
            randomAccessFile = new RandomAccessFile("d:\\Temp\\allFilesContent2.txt", "r");
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            System.out.println(randomAccessFile.readLine());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
