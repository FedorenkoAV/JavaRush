package com.javarush.task.task18.task1826;

/*
Шифровка
*/

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        if (args.length != 3) {
            return;
        }
        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(args[1]));
             BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(args[2]))) {
            while (bufferedInputStream.available() > 0) {
                bufferedOutputStream.write(~bufferedInputStream.read());
//                switch (args[0]) {
//                    case "-e":
//
//                        break;
//                    case "-d":
//                        break;
//                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}






























