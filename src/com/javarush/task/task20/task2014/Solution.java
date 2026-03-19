package com.javarush.task.task20.task2014;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
Serializable Solution
*/

public class Solution implements Serializable {
    public static void main(String[] args) {
        System.out.println(new Solution(4));
        Solution savedObject = new Solution(4);
        Solution loadedObject = new Solution(8);
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("solObj.txt"))) {
            outputStream.writeObject(savedObject);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (ObjectInputStream objectStream = new ObjectInputStream(new FileInputStream("solObj.txt"));
        ) {
            loadedObject = (Solution) objectStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        if (loadedObject.string.equals(savedObject.string)) {
            System.out.println("Это один объект");
        } else {
            System.out.println("Это разные объекты");
        }
    }

    transient private final String pattern = "dd MMMM yyyy, EEEE";
    transient private Date currentDate;
    transient private int temperature;
    String string;

    public Solution(int temperature) {
        this.currentDate = new Date();
        this.temperature = temperature;

        string = "Today is %s, and the current temperature is %s C";
        SimpleDateFormat format = new SimpleDateFormat(pattern);
        this.string = String.format(string, format.format(currentDate), temperature);
    }

    @Override
    public String toString() {
        return this.string;
    }
}






























