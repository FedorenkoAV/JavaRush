package com.javarush.task.task19.task1916;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

/*
Отслеживаем изменения
*/

public class Solution {
    public static List<LineItem> lines = new ArrayList<LineItem>();

    public static void main(String[] args) throws IOException {
        String fileName1;
        String fileName2;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            fileName1 = reader.readLine();
            fileName2 = reader.readLine();
        }
        List<String> file1Lines = new ArrayList<>();
        List<String> file2Lines = new ArrayList<>();
        try (BufferedReader bufferedReader1 = new BufferedReader(new FileReader(fileName1));
             BufferedReader bufferedReader2 = new BufferedReader(new FileReader(fileName2))) {
            while (bufferedReader1.ready()) {
                file1Lines.add(bufferedReader1.readLine());
            }
            while (bufferedReader2.ready()) {
                file2Lines.add(bufferedReader2.readLine());
            }
        }
        int index1 = 0;
        int index2 = 0;
        while (true) {
            String file1line1 = "";
            String file2line1 = "";
            if (index1 < file1Lines.size()) {
                file1line1 = file1Lines.get(index1);
            }
            if (index2 < file2Lines.size()) {
                file2line1 = file2Lines.get(index2);
            }
            if (index1 >= file1Lines.size() & index2 >= file2Lines.size()) {
                break;
            }
            if (file1line1.equals(file2line1)) {
                lines.add(new LineItem(Type.SAME, file1line1));
                index1++;
                index2++;
                continue;
            }
            //Здесь уже ясно, что строки не равны
            //Поэтому читаем следующую строку из fileName1
            String file1line2 = "";
            if ((index1 + 1) < file1Lines.size()) {
                file1line2 = file1Lines.get(index1 + 1);
            }
            if (file1line2.equals(file2line1)) {
                lines.add(new LineItem(Type.REMOVED, file1line1));
                index1++;
                continue;
            }
            //Ни первая, ни вторая строки из первого файла не совпали с первой строкой из второго
            lines.add(new LineItem(Type.ADDED, file2line1));
            index2++;
        }
        for (LineItem item : lines) {
            System.out.println(item.line + " " + item.type);
        }
        System.out.println(lines);
    }

    public static enum Type {
        ADDED,        //добавлена новая строка
        REMOVED,      //удалена строка
        SAME          //без изменений
    }

    public static class LineItem {
        public Type type;
        public String line;

        public LineItem(Type type, String line) {
            this.type = type;
            this.line = line;
        }
    }
}






























