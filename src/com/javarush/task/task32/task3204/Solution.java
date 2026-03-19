package com.javarush.task.task32.task3204;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/* 
Генератор паролей
*/

public class Solution {
    public static void main(String[] args) {
        ByteArrayOutputStream password = getPassword();
        System.out.println(password.toString());
    }

    public static ByteArrayOutputStream getPassword() {
        String LOWER = "abcdefghijklmnopqrstuvwxyz";
        String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String DIGITS = "0123456789";
        //String PUNCTUATION = "!@#$%&*()_+-=[]|,./?><";
        int passwordLength = 8;

        StringBuilder allAllowed = new StringBuilder();
        allAllowed.append(LOWER).append(UPPER).append(DIGITS);
        byte[] b = new byte[passwordLength];

        Random random = new Random();

        List<Integer> positionsList = Stream.generate(() -> random.nextInt(b.length))
                .distinct()
                .limit(b.length)
                .collect(Collectors.toList());

        b[positionsList.get(0)] = (byte) LOWER.charAt(random.nextInt(LOWER.length()));
        b[positionsList.get(1)] = (byte) UPPER.charAt(random.nextInt(UPPER.length()));
        b[positionsList.get(2)] = (byte) DIGITS.charAt(random.nextInt(DIGITS.length()));

        ByteArrayOutputStream password = new ByteArrayOutputStream();

        for (int i = 3; i < b.length; i++) {
            b[positionsList.get(i)] = (byte) allAllowed.charAt(random.nextInt(allAllowed.length()));
        }
        password.write(b, 0, b.length);
        return password;
    }
}
