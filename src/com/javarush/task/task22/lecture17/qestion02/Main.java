package com.javarush.task.task22.lecture17.qestion02;

public class Main {
    public static void main(String[] args) {
        String str1 = new String("qwertyuiop");
        String str2 = new String("QWERTYUIOP");
        if(str1.equalsIgnoreCase(str2)) {
            System.out.println("Эти строки равны.");
        } else {
            System.out.println("Эти строки НЕ равны.");
        }
    }
}
