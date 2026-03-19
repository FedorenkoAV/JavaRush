package com.javarush.task.task16.task1632;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Thread5 extends Thread {
    @Override
    public void run() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String stringLine;
        int summ = 0;
        while (true) {
            try {
                stringLine = reader.readLine();
                if (stringLine.equals("N")) {
                    System.out.println(summ);
                    break;
                }
                summ += Integer.parseInt(stringLine);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}