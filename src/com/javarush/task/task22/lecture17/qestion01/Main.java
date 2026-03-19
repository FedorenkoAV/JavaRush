package com.javarush.task.task22.lecture17.qestion01;

public class Main {
    public static void main(String[] args) {
        String str1 = new String("qwertyuiop");
        String str2 = new String("qwertyuiop");
        if(str1.equals(str2)) {
            System.out.println("Эти строки равны.");
        } else {
            System.out.println("Эти строки НЕ равны.");
        }
    }
}
