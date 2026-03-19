package com.javarush.task.task37.task3707;

import java.io.*;
import java.util.ArrayList;

public class Solution {
//    public static void main(String[] args) {
//        AmigoSet<String> amigoSet = new AmigoSet<>();
//        for (int i=0; i<10; i++)
//            amigoSet.add("number"+i);
//
//        AmigoSet<String> newAmigo = (AmigoSet<String>) amigoSet.clone();
//        amigoSet.add("last element");
//        newAmigo.add("next element");
//        System.out.println(amigoSet.size()+" "+newAmigo.size());
//        for (String i : amigoSet)
//            System.out.println(i);
//        System.out.println();
//        for (String i : newAmigo)
//            System.out.println(i);

    //    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
//        ByteArrayOutputStream byteArray = new ByteArrayOutputStream();
        FileOutputStream fos = new FileOutputStream("d:\\Temp\\AmigoSet.txt");
        ObjectOutputStream out = new ObjectOutputStream(fos);
        System.out.println("Создаю новый AmigoSet<Integer>");
        AmigoSet<Integer> amigoSet = new AmigoSet<>(new ArrayList<Integer>() {{
            add(5);
            add(4);
            add(12);
        }});
        System.out.println("Провожу сериализацию AmigoSet<Integer> в файл AmigoSet.txt");
        out.writeObject(amigoSet);
        //ByteArrayInputStream byteInput = new ByteArrayInputStream(byteArray.toByteArray());
        FileInputStream fis = new FileInputStream("d:\\Temp\\AmigoSet.txt");
        ObjectInputStream in = new ObjectInputStream(fis);
        System.out.println("Провожу десериализацию AmigoSet<Integer> из файла AmigoSet.txt");
        AmigoSet<Integer> restoredSet = (AmigoSet<Integer>) in.readObject();
        System.out.println(amigoSet.equals(restoredSet));
    }
}