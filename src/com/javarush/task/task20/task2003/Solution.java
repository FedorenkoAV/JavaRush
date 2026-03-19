package com.javarush.task.task20.task2003;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/*
Знакомство с properties
*/

public class Solution {

    public static Map<String, String> runtimeStorage = new HashMap<>();

    public static void save(OutputStream outputStream) throws Exception {
        //напишите тут ваш код
        //создаем объект Properties
        Properties properties = new Properties();

        //проходимся по runtimeStorage и заносим пары ключ - значение в properties
//        for (Map.Entry<String, String> entry : runtimeStorage.entrySet()) {
//            properties.setProperty(entry.getKey(), entry.getValue());
//        }
        properties.putAll(runtimeStorage);
        //выгружаем данные из properties в файл
        properties.store(outputStream, "");
    }

    public static void load(InputStream inputStream) throws IOException {
        //напишите тут ваш код
        //создаем объект Properties и загружаем в него данные из файла.
        Properties properties = new Properties();
        properties.load(inputStream);

        //проходимся по всем ключам и заносим все их значения в runtimeStorage

        for (String key : properties.stringPropertyNames()) {
            runtimeStorage.put(key, properties.get(key).toString());
        }
    }

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             FileInputStream fos = new FileInputStream(reader.readLine())) {
            load(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println(runtimeStorage);
    }
}






























