package com.javarush.task.task30.lecture11.qestion09;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    Map<String, String> hexToBin;

    public Main() {
        hexToBin = new HashMap<>();

        hexToBin.put("0", "0000");
        hexToBin.put("1", "0001");
        hexToBin.put("2", "0010");
        hexToBin.put("3", "0011");
        hexToBin.put("4", "0100");
        hexToBin.put("5", "0101");
        hexToBin.put("6", "0110");
        hexToBin.put("7", "0111");
        hexToBin.put("8", "1000");
        hexToBin.put("9", "1001");
        hexToBin.put("A", "1010");
        hexToBin.put("B", "1011");
        hexToBin.put("C", "1100");
        hexToBin.put("D", "1101");
        hexToBin.put("E", "1110");
        hexToBin.put("F", "1111");
    }

    public static void main(String[] args) {
        System.out.println(new Main().hexToBin("AC"));
        System.out.println(new Main().hexToBin("ffffffff54"));
        System.out.println();
        System.out.println(new Main().hexToBin2("AC"));
        System.out.println(new Main().hexToBin2("ffffffff54"));
    }

    private String hexToBin(String hexString) {
        return new BigInteger(hexString, 16).toString(2);
    }

    private String hexToBin2(String hexString) {
        //Переводим из 16-й системы в 2-ю
        return hexString.toUpperCase().codePoints()
                .mapToObj(c -> String.valueOf((char) c))
                .map(s -> hexToBin.get(s))
                .collect(Collectors.joining());
    }
}
