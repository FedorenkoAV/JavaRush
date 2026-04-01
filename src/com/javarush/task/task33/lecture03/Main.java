//package com.javarush.task.task33.lecture03;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import java.io.IOException;
//import java.io.StringReader;
//import java.io.StringWriter;
//
//public class Main {
//    public static void main(String[] args) throws IOException {
//        serial();
//        deserial();
//    }
//
//    private static void serial() throws IOException {
//        //создание объекта для сериализации в JSON
//        Cat cat = new Cat();
//        cat.name = "Murka";
//        cat.age = 5;
//        cat.weight = 4;
//
//        //писать результат сериализации будем во Writer(StringWriter)
//        StringWriter writer = new StringWriter();
//
//        //это объект Jackson, который выполняет сериализацию
//        ObjectMapper mapper = new ObjectMapper();
//
//        // сама сериализация: 1-куда, 2-что
//        mapper.writeValue(writer, cat);
//
//        //преобразовываем все записанное во StringWriter в строку
//        String result = writer.toString();
//        System.out.println(result);
//    }
//
//    private static void deserial() throws IOException {
//        String jsonString = "{ \"alias\":\"Murka\", \"age\":5}";
//        StringReader reader = new StringReader(jsonString);
//
//        ObjectMapper mapper = new ObjectMapper();
//
//        Cat cat = mapper.readValue(reader, Cat.class);
//    }
//}
