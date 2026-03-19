package com.javarush.task.task30.lecture11.qestion08;

import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    Map<String, String> hexToBin;
    Map<String, String> binToOct;

    public Main() {
        hexToBin = new HashMap<>();
        binToOct = new HashMap<>();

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

        binToOct.put("000", "0");
        binToOct.put("001", "1");
        binToOct.put("010", "2");
        binToOct.put("011", "3");
        binToOct.put("100", "4");
        binToOct.put("101", "5");
        binToOct.put("110", "6");
        binToOct.put("111", "7");
    }

    public static void main(String[] args) {
        System.out.println(new Main().hexToOct("AC"));
        System.out.println(new Main().hexToOct("ffffffff54"));
    }

    public String hexToOct2(String hexString) {
        System.out.println(hexString);
        //Переводим из 16-й системы в 2-ю
        String binString = hexString.toUpperCase().codePoints()
                .mapToObj(c -> String.valueOf((char) c))
                .map(s -> hexToBin.get(s))
                .collect(Collectors.joining());

        //Дополняем нулями 2-ю строку, чтобы можно было разделить на подстроки по 3 символа
        StringBuilder stringBuilder = new StringBuilder(binString);
        while (stringBuilder.length() % 3 != 0) {
            stringBuilder.insert(0, 0);
        }
        System.out.println(stringBuilder);

        //Делим на подстроки по 3 символа
        List<String> stringList = new ArrayList<>();
        for (int i = 0; i < stringBuilder.length(); i = i + 3) {
            stringList.add(stringBuilder.substring(i, i + 3));
        }

        //переводим в 8-ю систему
        return stringList.stream()
                .map(s -> binToOct.get(s))
                .collect(Collectors.joining());
    }

    public String hexToOct(String hexString) {
        return new BigInteger(hexString, 16).toString(8);
    }
}
