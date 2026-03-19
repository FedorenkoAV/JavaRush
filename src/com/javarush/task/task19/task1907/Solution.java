package com.javarush.task.task19.task1907;

/*
Считаем слово
*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) {
        String fileName = "";
        try(BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            fileName = reader.readLine();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        try(BufferedReader reader = new BufferedReader (new FileReader(fileName))) {
            //reader.lines()
            //.flatMap(line -> Stream.of(line.split(" +")))
            //.flatMap(line -> Arrays.stream(line.split(" +")))
            //.filter(word -> word.equals("world"))
            //.count();
            int count = 0;
            while(reader.ready()) {
                String line = reader.readLine();
                String[] words = line.split("\\W+");
                for(String word : words) {
                    if(word.equals("world")) {
                        count++;
                    }
                }
            }
            System.out.println(count);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}