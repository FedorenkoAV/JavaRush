package com.javarush.task.task08.task0812;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Cамая длинная последовательность
*/
public class Solution {
    public static void main(String[] args) throws IOException {
        //напишите тут ваш код
        Scanner scaner = new Scanner(System.in);
        List<Integer> integerArrayList = new ArrayList<>();
        int counter = 0;
        while (scaner.hasNext()) {
            if (scaner.hasNextInt()) {
                integerArrayList.add(scaner.nextInt());
                counter++;
            } else {
                scaner.next();
            }
            if (counter >= 10) break;
        }
        scaner.close();

        ArrayList<Integer> countersArrayList = new ArrayList<>();
        counter = 1;
        for (int i = 0; i < integerArrayList.size() - 1; i++) {
            if (integerArrayList.get(i).equals(integerArrayList.get(i + 1))) {
                counter++;
            } else {
                countersArrayList.add(counter);
                counter = 1;
            }
        }
        countersArrayList.add(counter);
        countersArrayList.sort(null);
//        for (int integer : integerArrayList) {
//            System.out.print(integer + " ");
//        }
//        System.out.println();
//        for (int count: countersArrayList) {
//            System.out.print(count + " ");
//        }
//        System.out.println();
        System.out.println(countersArrayList.get(countersArrayList.size() - 1));
    }
}