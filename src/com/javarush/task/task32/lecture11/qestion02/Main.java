package com.javarush.task.task32.lecture11.qestion02;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        try (Stream<String> lines = Files.lines(Paths.get("d:\\Temp\\Лев Толстой. Война и Мир.txt"), Charset.forName("windows-1251"))) {
            String line = lines.skip(1000).findFirst().orElse("");
            System.out.println(line);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
