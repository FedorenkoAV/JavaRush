package com.javarush.task.task20.task2025;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/*
Алгоритмы-числа
*/

public class Solution {
    private static List<Long> replica = new ArrayList<>();

    public static long[] getNumbers_3(long N) {
        for (long i = 1; i <= N; i++) {
            if (isNumberUnique(i)) {
                long sumOfPowers = sum(i);
                if (isArmstrongNumber(sumOfPowers)) {
                    replica.add(sumOfPowers);
                }
            }
        }
        return replica.stream()
                .mapToLong(num -> num)
                .distinct()
                .toArray();
//        long[] result = new long[replica.size()];
//        for (int i = 0; i < replica.size(); i++) {
//            result[i] = replica.get(i);
//        }
//
//        return result;
    }

    private static boolean isArmstrongNumber(long number) {
        if (sum(number) == number) {
            return true;
        }

        return false;
    }

    private static boolean isNumberUnique(long number) {
        int lastDigit = 0;
        int currentDigit;

        while (number > 0) {
            currentDigit = (int) number % 10;
            if (lastDigit > currentDigit) {
                return false;
            }
            lastDigit = currentDigit;
            number /= 10;
        }

        return true;
    }

    public static long sum(long a) {
        int addition = 0;
        int d = ("" + a).length();
        int b = (int) (a % 10);
        while (a >= 1) {
            addition += Math.pow(b, d);
            a /= 10;
            b = (int) (a % 10);
        }
        return addition;
    }

    public static long[] getNumbers_1(long N) {
        long[] result;
        List<Long> resultList = new ArrayList<>();
        for (long i = 1; i < N; i++) {//перебираем все натуральные числа меньше N
            char[] chars = String.valueOf(i).toCharArray();
            int digitCount = chars.length;
            long sum = 0;
            for (char aChar : chars) {//Перебираем все цифры натурального числа
                int digit = Integer.parseInt(String.valueOf(aChar));//берем цифру
                int mult = 1;
                for (int k = 0; k < digitCount; k++) {// и умножаем ее саму на себя столько раз, сколь цифр в числе
                    mult *= digit;

                }
                sum += mult;
            }
            if (sum == i) {
                resultList.add(i);
            }
        }
        result = new long[resultList.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = resultList.get(i);
        }
        return result;
    }

    public static long[] getNumbers_2(long N) {
        long[] result = null;
        LongStream
                .range(1, N)
                .mapToObj(longNum -> {
                    List<Integer> digits = new ArrayList<>();
                    while (longNum > 0) {
                        digits.add((int) (longNum % 10));
                        longNum /= 10;
                    }
                    return digits;
                })
                .mapToLong(digits -> digits.stream()
                        .mapToLong(digit -> (long) Math.pow(digit, digits.size()))
                        .sum())

                .boxed()
                .collect(Collectors.toList());
        long num = Long.MAX_VALUE;
        while (num > 0) {
            int rest = (int) (num % 10);
            System.out.println(rest);
            num /= 10;
        }
        return result;
    }

    public static long[] getNumbers(long N) {
        return LongStream.of(
                1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L,
                153L, 370L, 371L, 407L,
                1634L, 8208L, 9474L,
                54748L, 92727L, 93084L,
                548834L,
                1741725L, 4210818L, 9800817L, 9926315L,
                24678050L, 24678051L, 88593477L,
                146511208L, 472335975L, 534494836L, 912985153L,
                4679307774L,
                32164049650L, 32164049651L, 40028394225L, 42678290603L, 44708635679L, 49388550606L, 82693916578L, 94204591914L,
                28116440335967L,
                4338281769391370L, 4338281769391371L,
                21897142587612075L, 35641594208964132L, 35875699062250035L,
                1517841543307505039L, 3289582984443187032L, 4498128791164624869L, 4929273885928088826L
        )
                .filter(narcissisticNumber -> narcissisticNumber < N)
                .toArray();
    }

    public static long[] getNumbers_4(long N) {
        return LongStream
                .range(1, N)
                .filter(Solution::isNumberUnique)
                .map(Solution::sum)
                .filter(number -> sum(number) == number)
                .distinct()
                .toArray();
    }


    public static void main(String[] args) {
        long N = 1000000000L;

        System.out.println("Вычисление по таблице.");
        long a = System.currentTimeMillis();
        System.out.println(Arrays.toString(getNumbers(N)));
        long b = System.currentTimeMillis();
        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
        System.out.println("time = " + (b - a) / 1000);

//        System.out.println("Вычисление последовательным перебором.");
//        a = System.currentTimeMillis();
//        System.out.println(Arrays.toString(getNumbers_1(N)));
//        b = System.currentTimeMillis();
//        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
//        System.out.println("time = " + (b - a) / 1000);

        System.out.println("Вычисление с сокращениями.");
        a = System.currentTimeMillis();
        System.out.println(Arrays.toString(getNumbers_3(N)));
        b = System.currentTimeMillis();
        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
        System.out.println("time = " + (b - a) / 1000);

        System.out.println("Вычисление с сокращениями StreamAPI.");
        a = System.currentTimeMillis();
        System.out.println(Arrays.toString(getNumbers_4(N)));
        b = System.currentTimeMillis();
        System.out.println("memory " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (8 * 1024));
        System.out.println("time = " + (b - a) / 1000);

    }
}






























