package com.javarush.task.task22.task2212;

/*
Проверка номера телефона
*/

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/*
1) если номер начинается с '+', то он содержит 12 цифр
2) если номер начинается с цифры или открывающей скобки, то он содержит 10 цифр
3) может содержать 0-2 знаков '-', которые не могут идти подряд
4) может содержать 1 пару скобок '(' и ')' , причем если она есть, то она расположена левее знаков '-'
5) скобки внутри содержат четко 3 цифры
6) номер не содержит букв
7) номер заканчивается на цифру
 */
public class Solution {
    public static boolean checkTelNumber(String telNumber) {
        if (telNumber == null || telNumber.isEmpty()) {
            System.out.println("Передана пустая строка.");
            return false;
        }
        List<Character> characters = telNumber.chars()
                .mapToObj(e->(char)e)
                .collect(Collectors.toList());

        if (Collections.frequency((characters), '-') > 2) {
            System.out.printf("В номере %s число знаков '-' больше двух.%n", telNumber);
            return false;
        }

        Pattern pattern;
        Matcher matcher;
//        pattern = Pattern.compile("(\\+\\d{2})?(\\(?\\d{3}\\)?)(\\d(-(?!-))?|(-(?!-))?\\d){6}(\\d)");
        pattern = Pattern.compile("(\\+\\d{2})?((\\()?(\\d{3})(\\))?)(\\d(-(?!-))?|(-(?!-))?\\d){6}(\\d)");
        matcher = pattern.matcher(telNumber);
        if (matcher.matches()) {
            for (int i = 0; i < matcher.groupCount(); i++) {
                System.out.println(i + ": " + matcher.group(i));
            }
            if(matcher.group(3) == null && matcher.group(5) != null) {
                System.out.printf("В номере %s закрывающая скобка без открывающей.%n", telNumber);
                return false;
            }
            if(matcher.group(3) != null && matcher.group(5) == null) {
                System.out.printf("В номере %s открывающая скобка без закрывающей.%n", telNumber);
                return false;
            }
            return true;
        }
        System.out.printf("Номер %s не проходит по шаблону.%n", telNumber);
        return false;
    }

    public static void main(String[] args) {
        String[] numbers = {"(345)0512027",
                "+380501234567",
                "+38(050)1234567",
                "+38050123-45-67",
                "050123-4567",
                "+38)050(1234567",
                "+38(050)1-23-45-6-7",
                "050ххх4567",
                "050123456",
                "0501234--56",
                "(0)501234567"};
        for (String number : numbers) {
            System.out.println(number + " - " + checkTelNumber(number));
        }
        HashMap<String, Boolean> phones = new HashMap<>();
        phones.put("+380501234567", true);
        phones.put("+38(050)1234567", true);
        phones.put("+38050123-45-67", true);
        phones.put("+38(050)1-23-45-6-7", false);
        phones.put("050ххх4567", false);
        phones.put("050123456", false);
        phones.put("(0)501234567", false);
        phones.put("050123-4567", true);
        phones.put("(380)501234567", false);
        phones.put("+38050123--4567", false);
        phones.put("050123--4567", false);
        phones.put("0-50123-4567", true);
        phones.put("+38)050(1234567", false);
        phones.put("050���4567", false);
        phones.put("050123456=false", false);
        phones.put("+38-(050)1234567", false);
        phones.put("+38((050)1234567", false);
        phones.put("+5(0--5)1234567", false);
        phones.put("1-23456789-0", true);
        phones.put("+38051202(345)-7", true);
        phones.put("+38051202(345)7", true);
        phones.put("(345)0512027", true);
        phones.put("+-313450531202", true);
        phones.put("+313450--531202", false);
        phones.put("38xx501A34567", false);
        phones.put("3805012345", true);
        phones.put("+38(0501234567", false);
        phones.put("+38(05)1234567", false);
        phones.put("(3)80501234567", false);
        phones.put("380-50123-45", true);
        phones.put("(380)501-234567", false);
        phones.put("(38-0)501234567", false);
        phones.put("380-(501)234567", false);
        phones.put("380(50-1)234567", false);
        phones.put("380(501)(23)4567", false);
        phones.put("+38050123(456)7", true);
        phones.put("+38050123(456)76", false);
        phones.put("+380501234(567)", false);
        phones.put("3-805-0123-45", false);
        phones.put("-3805-012345", false);
        phones.put("3805-012345-", false);
        phones.put("+38(05)01234567", false);
        phones.put("+38(0501)234567", false);
        phones.put("7-4-4123689-5", false);
        phones.put("+313450--531202Э", false);
        phones.put("++380501234567", false);
        phones.put("(111)111111111", false);
        phones.put("AB", false);
        phones.put("1AB1", false);
        phones.put("aB", false);
        phones.put("12345678910", false);
        phones.put("+38", false);
        phones.put("222222-2222", true);
        phones.put("(050)34(125)6-7", false);


        for (Map.Entry<String, Boolean> pair : phones.entrySet()) {
            if (checkTelNumber(pair.getKey()) != pair.getValue())
                System.out.println("ERROR:Should be:" + pair.getValue() + " checkTelNumber:" + checkTelNumber(pair.getKey()) + " " + pair.getKey());
        }

    }
}






























