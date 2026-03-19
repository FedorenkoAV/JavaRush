package com.javarush.task.task15.task1527;

/*
Парсер реквестов
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) {
        //add your code here
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String url = null;
        try {
            url = reader.readLine();
            url = url.substring(url.indexOf('?') + 1);//список параметров начинается после '?'
            String[] values = url.split("&");//список параметров разделяется "&"
            for (String s : values) {
                if (s.contains("=")) {
                    System.out.print(s.substring(0, s.lastIndexOf('=')) + " ");//если параметр заканчивается знаком '='
                } else {
                    System.out.print(s + " ");//
                }
            }
            System.out.println();
            for (String val : values) {
                if(!val.startsWith("obj")) continue;
                String objVal = val.substring(4);
//                if(!objVal.contains("."))  {
//                    alert(objVal);
//                    continue;
//                }
                try {
                    alert(Double.parseDouble(objVal));
                } catch (NumberFormatException e) {
                    alert(objVal);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void alert(double value) {
        System.out.println("double: " + value);
    }

    public static void alert(String value) {
        System.out.println("String: " + value);
    }
}