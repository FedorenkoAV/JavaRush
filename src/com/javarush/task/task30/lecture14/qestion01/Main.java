package com.javarush.task.task30.lecture14.qestion01;

import static java.lang.Double.longBitsToDouble;

public class Main {
    public static void main(String[] args) {
        System.out.println(Double.NaN + 0.0);
        System.out.println(0.0 / 0.0);
        System.out.println(Double.POSITIVE_INFINITY / Double.POSITIVE_INFINITY);
        System.out.println(0.0 * Double.POSITIVE_INFINITY);
        System.out.println(Double.POSITIVE_INFINITY + Double.NEGATIVE_INFINITY);
        System.out.println(Math.sqrt(-1.0));
        System.out.println(Math.log(-1.0));
        System.out.println(longBitsToDouble(0x7ff8000000000000L));
        System.out.println(longBitsToDouble(0xfff8000000000000L));
    }
}
