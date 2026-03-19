package com.javarush.task.task25.task2512;

import java.util.LinkedList;
import java.util.List;

/*
Живем своим умом
*/

public class Solution implements Thread.UncaughtExceptionHandler {

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        t.interrupt();
        List<Throwable> throwables = new LinkedList<>();
        Throwable cause = e;
        do {
            throwables.add(cause);
            cause = cause.getCause();
        } while (cause != null);
        for (int i = throwables.size(); i > 0; i--) {
            System.out.println(throwables.get(i - 1));
        }
    }

    public static void main(String[] args) {
        new Solution().uncaughtException(Thread.currentThread(), new Exception("ABC", new RuntimeException("DEF", new IllegalAccessException("GHI"))));
    }
}






























