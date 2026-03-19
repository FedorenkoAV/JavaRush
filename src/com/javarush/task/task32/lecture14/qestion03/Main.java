package com.javarush.task.task32.lecture14.qestion03;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RandomAccessFile randomAccessFile = null;
        try {
            randomAccessFile = new RandomAccessFile("d:\\Temp\\allFilesContent3.txt", "rw");
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            randomAccessFile.seek(200);
            randomAccessFile.writeBytes("Hello word!");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
