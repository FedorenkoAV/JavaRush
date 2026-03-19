package com.javarush.task.task14.task1411;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/*
User, Loser, Coder and Proger
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Person person = null;
        String key = null;
        ArrayList<String> keys = new ArrayList<>();
        //тут цикл по чтению ключей, пункт 2
        while(true) {
            key = reader.readLine();
            if (!key.equals("user") && !key.equals("loser") && !key.equals("coder") && !key.equals("proger")) break;
            keys.add(key);
        }
        for (String tmpKey : keys) {
            //создаем объект, пункт 2
            if (tmpKey.equals("user")) person = new Person.User();
            if (tmpKey.equals("loser")) person = new Person.Loser();
            if (tmpKey.equals("coder")) person = new Person.Coder();
            if (tmpKey.equals("proger")) person = new Person.Proger();
            doWork(person); //вызываем doWork
        }
    }

    public static void doWork(Person person) {
        // пункт 3
        if (person instanceof Person.User) ((Person.User) person).live();
        if (person instanceof Person.Loser) ((Person.Loser) person).doNothing();
        if (person instanceof Person.Coder) ((Person.Coder) person).writeCode();
        if (person instanceof Person.Proger) ((Person.Proger) person).enjoy();
    }
}