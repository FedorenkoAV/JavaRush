package com.javarush.task.task17.task1721;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

/*
Транзакционность

.\2.JavaCore\src\com\javarush\task\task17\task1721\2
.\2.JavaCore\src\com\javarush\task\task17\task1721\2
.\2.JavaCore\src\com\javarush\task\task17\task1721\3
*/

public class Solution {
    public static List<String> allLines = new ArrayList<String>();
    public static List<String> forRemoveLines = new ArrayList<String>();

    public static void main(String[] args) throws IOException {
        String allLinesFile;
        String forRemoveLinesFile;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            allLinesFile = reader.readLine();
            forRemoveLinesFile = reader.readLine();
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(allLinesFile))) {
            while (reader.ready()) {
                allLines.add(reader.readLine());
            }
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(forRemoveLinesFile))) {
            while (reader.ready()) {
                forRemoveLines.add(reader.readLine());
            }
        }
        try {
            new Solution().joinData();
        } catch (CorruptedDataException e) {

        }
    }

    public void joinData() throws CorruptedDataException {
        if (allLines.containsAll(forRemoveLines)) {
            allLines.removeAll(forRemoveLines);
        } else {
            allLines = new ArrayList<>();
            throw (new CorruptedDataException());
        }
    }
}