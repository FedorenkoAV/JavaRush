package com.javarush.task.task33.task3303;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* 
Десериализация JSON объекта
*/

public class Solution {
    public static <T> T convertFromJsonToNormal(String fileName, Class<T> clazz) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        FileReader src = new FileReader(fileName);
        return mapper.readValue(src, clazz);
    }

    public static void main(String[] args) {
//        String fileName = "D:\\Temp\\cat.txt";
//        try {
//            Cat cat = convertFromJsonToNormal(fileName, Cat.class);
//            System.out.println("Name: " + cat.name);
//            System.out.println("Age: " + cat.age);
//            System.out.println("Weight: " + cat.weight);
//
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }
}

//@JsonAutoDetect
//class Cat
//{
//    public String name;
//    public int age;
//    public int weight;
//
//    Cat() { }
//}
