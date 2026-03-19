package com.javarush.task.task18.task1810;

/*
DownloadException
*/

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) throws Exception {
        String fileName;
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            fileName = reader.readLine();
            FileInputStream inputStream = null;
            try {
                inputStream = new FileInputStream(fileName);
                if(inputStream.available() < 1000) {
                    throw new DownloadException();
                }
            } finally {
                inputStream.close();
            }
        }
    }

    public static class DownloadException extends Exception {

    }
}