package com.javarush.task.task22.task2211;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

/*
Смена кодировки
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            return;
        }

        try (Stream<String> input = Files.lines(Paths.get(args[0]), Charset.forName("Windows-1251"));
             PrintWriter output = new PrintWriter(args[1], "UTF-8")) {
            input.forEachOrdered(output::println);
        }
    }
}






























