package com.javarush.task.task15.task1529;

/*
Осваивание статического блока
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) {

    }

    static {
        //add your code here - добавьте код тут
        reset();
    }

    public static CanFly result;

    public static void reset() {
        //add your code here - добавьте код тут
        int pas;
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String flyingObj;
        try {
            flyingObj = reader.readLine();
            switch (flyingObj) {
                case "helicopter":
                    result = new Helicopter();
                    break;
                case "plane":
                    pas = Integer.parseInt(reader.readLine());
                    result = new Plane(pas);
                    break;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}