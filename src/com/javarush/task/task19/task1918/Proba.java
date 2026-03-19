package com.javarush.task.task19.task1918;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Proba {
    public static void main(String[] args) {
        String text = "<span " +
                "><span><span><span></span></span></span></span>";
        String tag = "span";
        Pattern pattern = Pattern.compile("<" + tag + ".*?>");

        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            int start=matcher.start();
            int end=matcher.end();
            System.out.println("Найдено совпадение " + text.substring(start,end) + " с "+ start + " по " + (end-1) + " позицию");
        }
    }
}
