package com.javarush.task.task19.task1904;

/*
И еще один адаптер
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        try {
            PersonScannerAdapter personScannerAdapter = new PersonScannerAdapter(new Scanner(new File("D:\\Downloads\\Java\\project\\JavaRushTasks\\2.JavaCore\\src\\com\\javarush\\task\\task19\\task1904\\1.txt")));
            System.out.println(personScannerAdapter.read());
            System.out.println(personScannerAdapter.read());
            personScannerAdapter.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static class PersonScannerAdapter implements PersonScanner{

        private Scanner fileScanner;

        public PersonScannerAdapter(Scanner fileScanner) {
            this.fileScanner = fileScanner;
        }

        @Override
        public Person read() throws IOException {
            if(!fileScanner.hasNextLine()) {
                throw new IOException();
            }
            String line = fileScanner.nextLine();
            String[] personArray = line.split(" ", 4);
            DateFormat format = new SimpleDateFormat("dd MM yyyy");
            Date birthday = new Date();
            try {
                birthday = format.parse(personArray[3]);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            return new Person(personArray[1], personArray[2], personArray[0], birthday);
        }

        @Override
        public void close() throws IOException {
            fileScanner.close();
        }
    }
}






























