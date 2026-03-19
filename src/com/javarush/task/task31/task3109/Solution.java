package com.javarush.task.task31.task3109;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* 
Читаем конфиги
*/

public class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Properties properties = solution.getProperties("C:/Users/User/javarush/2256972/javarush-project/src/com/javarush/task/task31/task3109/properties.xml");
        properties.list(System.out);

        properties = solution.getProperties("C:/Users/User/javarush/2256972/javarush-project/src/com/javarush/task/task31/task3109/properties.txt");
        properties.list(System.out);

        properties = solution.getProperties("C:/Users/User/javarush/2256972/javarush-project/src/com/javarush/task/task31/task3109/notExists");
        properties.list(System.out);
    }

    public Properties getProperties(String fileName) {
        String fileSeparator = File.separator;
        String s = fileName.replaceAll(Pattern.quote("/"),
                Matcher.quoteReplacement(fileSeparator));
        File file = new File(s);

//создаем объект Properties и загружаем в него данные из файла.
        Properties properties = new Properties();
        try {
            if (s.endsWith(".xml")) {
                properties.loadFromXML(new FileInputStream(file));
            } else {
                properties.load(new FileReader(file));
            }
        } catch (IOException e) {
//            return properties;
        }
        return properties;
    }
}
