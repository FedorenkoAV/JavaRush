package com.javarush.task.task16.task1629;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution2 {
    public static volatile BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws InterruptedException {
        Read3Strings read3Strings1 = new Read3Strings();
        Read3Strings read3Strings2 = new Read3Strings();

        Thread t1 = new Thread(read3Strings1);
        Thread t2 = new Thread(read3Strings2);

        //add your code here - добавьте код тут
        read3Strings1.printResult();
        read3Strings2.printResult();
        t1.start();
        t1.join();
        t2.start();
        t2.join();

        read3Strings1.printResult();
        read3Strings2.printResult();
    }

    //add your code here - добавьте код тут
    public static class Read3Strings implements Runnable {

        private String result = "";

        @Override
        public void run() {
            try {
                for (int i = 0; i < 3; i++) {
                    result = result.concat(Solution.reader.readLine() + " ");
                    printResult();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public void printResult() {
            System.out.println(result + " by " + Thread.currentThread().getName() + " in state " + Thread.currentThread().getState());
        }
    }
}