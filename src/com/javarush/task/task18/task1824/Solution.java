package com.javarush.task.task18.task1824;

/*
Файлы и исключения
*/

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner;
        String fileName;
        while (true) {
            scanner = new Scanner(System.in);
            fileName = scanner.nextLine().trim();
            try (BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileName))){

            } catch (FileNotFoundException e) {
                System.out.println(fileName);
                break;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}






























