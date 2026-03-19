package com.javarush.task.task22.task2209;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
Составить цепочку слов
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName = reader.readLine();
//        String fileName = "C:\\Users\\139\\YandexDisk\\JavaProjects\\JavaRushTasks\\3.JavaMultithreading\\src\\com\\javarush\\task\\task22\\task2209\\1";
        String[] words;
        try (Stream<String> input = Files.lines(Paths.get(fileName), StandardCharsets.UTF_8)) {
            words = input
                    .flatMap(line -> Arrays.stream(line.split(" ")))
                    .toArray(String[]::new);
        }
        StringBuilder result = getLine(words);
        System.out.println(result);
    }

    public static StringBuilder getLine(String... words) {
        List<String> chains = new ArrayList<>();
        List<String> wordsFixedList = Arrays.asList(words);
        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            List<String> wordsList = new ArrayList<>(wordsFixedList);
            wordsList.remove(word);
            getWord(word, wordsList, new StringBuilder(word), chains);

        }
        return new StringBuilder(chains.stream().filter(chain -> chain.split(" ").length == words.length).findFirst().orElse(""));
    }

    public static void getWord(String word, List<String> wordsList, StringBuilder chain, List<String> chains) {
        char charAtEnd = word.toLowerCase().charAt(word.length() - 1);
        for (String currentWord : wordsList) {
            if (currentWord.isEmpty()) {
                continue;
            }
            if (currentWord.toLowerCase().charAt(0) == charAtEnd) {
                if (wordsList.size() > 1) {
                    List<String> wordsList2 = wordsList.stream().filter(w -> !w.equals(currentWord)).collect(Collectors.toList());
                    chain.append(" ").append(currentWord);
                    getWord(currentWord, wordsList2, chain, chains);
                    chain.delete(chain.lastIndexOf(" "), chain.length());
                } else {
                    chain.append(" ").append(currentWord);
                    chains.add(chain.toString());
                    chain.delete(chain.lastIndexOf(" "), chain.length());
                }
            }
        }
    }
}






























