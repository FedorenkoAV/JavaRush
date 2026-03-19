package com.javarush.task.task20.task2010;

import java.io.*;

/*
Как сериализовать что-то свое?
*/

public class Solution {

    public static class Object implements Serializable{
        public String string1;
        public String string2;
    }

    public static int stringCount;

    public static class String implements Serializable{
        private final int number;

        public String() {
            number = ++stringCount;
        }

        public void print() {
            System.out.println("string #" + number);
        }
    }

    public static void main(java.lang.String[] args) throws IOException, ClassNotFoundException {
        Solution.Object solObj1 = new Solution.Object();
        solObj1.string1 = new String();
        solObj1.string2 = new String();
        Solution.Object solObj2 = new Solution.Object();
        solObj2.string1 = new String();
        solObj2.string2 = new String();
        Solution.Object solObj3 = new Solution.Object();
        solObj3.string1 = new String();
        solObj3.string2 = new String();
//save cat to file
        FileOutputStream fileOutput = new FileOutputStream("solObj3");
        ObjectOutputStream outputStream = new ObjectOutputStream(fileOutput);
        outputStream.writeObject(solObj3);
        fileOutput.close();
        outputStream.close();

        //load cat from file
        FileInputStream fiStream = new FileInputStream("solObj3");
        ObjectInputStream objectStream = new ObjectInputStream(fiStream);
        java.lang.Object object = objectStream.readObject();
        fiStream.close();
        objectStream.close();

        Solution.Object solObj4 = (Solution.Object)object;
        System.out.println("");
    }


}






























