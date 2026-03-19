package com.javarush.task.task30.lecture14.qestion02;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println(Double.POSITIVE_INFINITY);
        System.out.println(Double.NEGATIVE_INFINITY);
        System.out.println(1 / 0.0);
        System.out.println(-1.0 / 0.0);
        System.out.println(Double.longBitsToDouble(0x7ff0000000000000L));
        System.out.println(Double.longBitsToDouble(0xfff0000000000000L));
        BigDecimal bigDecimal1 = BigDecimal.valueOf(Double.MAX_VALUE);
        BigDecimal bigDecimal2 = BigDecimal.valueOf(Double.MAX_VALUE);
        BigDecimal bigDecimal3 = bigDecimal1.add(bigDecimal2);
        System.out.println(bigDecimal3.doubleValue());
    }
}
