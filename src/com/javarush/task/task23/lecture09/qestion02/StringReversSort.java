package com.javarush.task.task23.lecture09.qestion02;

//import com.sun.xml.internal.ws.policy.privateutil.PolicyUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StringReversSort {

    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        strings.add("альфа");
        strings.add("бета");
        strings.add("гамма");
        strings.add("омега");
        strings.add("дельта");
        strings.add("лямбда");

        //1
        strings.sort(Comparator.reverseOrder());
        //2
        //Collections.reverse(strings);
        for (String str : strings) {
            System.out.println(str);
        }


    }
}
