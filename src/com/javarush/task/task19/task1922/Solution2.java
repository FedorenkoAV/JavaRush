package com.javarush.task.task19.task1922;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Solution2 {
    public static List<String> words = new ArrayList<String>();

    static {
        words.add("А");
        words.add("Б");
        words.add("В");
//        words.add("файл");
//        words.add("вид");
//        words.add("В");
    }

    public static void main(String[] args) throws IOException {
        String fileName;
        List<String> fileList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            fileName = reader.readLine();
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            while (reader.ready()) {
                fileList.add(reader.readLine());
            }
        }
        fileList.stream()
        .map(line -> Arrays.stream(line.split(" ")))

        .forEach(lineStream -> {
            System.out.print(lineStream.peek(word -> System.out.println(word + ",")));
            System.out.println();
        });

    }
}
