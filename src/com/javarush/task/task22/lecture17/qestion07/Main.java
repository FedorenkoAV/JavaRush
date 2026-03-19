package com.javarush.task.task22.lecture17.qestion07;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        String s = "Мама мыла раму, а Шура - шары.";
        Deque<Character> stack = new ArrayDeque<>();
        char[] chars = s.toCharArray();
        for (char ch : chars) {
            stack.push(ch);
        }
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();


    }
}
