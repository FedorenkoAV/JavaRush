package com.javarush.task.task20.task2017;

import java.io.*;

/*
Десериализация
*/

public class Solution implements Serializable{
    public A getOriginalObject(ObjectInputStream objectStream) {
        try {
            return (A) objectStream.readObject();
        } catch (Exception e) {
            return null;
        }
    }

    public class A implements Serializable {
    }

    public class B extends A {
        public B() {
            System.out.println("inside B");
        }
    }

    public void setOriginalObject(A a, ObjectOutputStream outputStream) {
        try {
            outputStream.writeObject(a);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении объекта: " + e.getMessage());
//            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        Solution.A a = solution.new A();
        Solution.B b = solution.new B();

        ObjectOutputStream outputStream = null;
        try {
            outputStream = new ObjectOutputStream(new FileOutputStream("AObj.txt"));
            solution.setOriginalObject(a, outputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        ObjectOutputStream outputStream2 = null;
        try {
            outputStream2 = new ObjectOutputStream(new FileOutputStream("BObj.txt"));
            solution.setOriginalObject(b, outputStream2);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            A newA1 = solution.getOriginalObject(new ObjectInputStream(new FileInputStream("AObj.txt")));
            //B newB1 = (B) solution.getOriginalObject(new ObjectInputStream(new FileInputStream("AObj.txt")));
            A newA2 = solution.getOriginalObject(new ObjectInputStream(new FileInputStream("BObj.txt")));
            B newB2 = (B) solution.getOriginalObject(new ObjectInputStream(new FileInputStream("BObj.txt")));
            System.out.println("a: " + a);
            System.out.println("b: " + b);
            System.out.println("newA1: " + newA1);
            //System.out.println("newB1: " + newB1);
            System.out.println("newA2: " + newA2);
            System.out.println("newB2: " + newB2);
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}






























