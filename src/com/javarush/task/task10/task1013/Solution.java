package com.javarush.task.task10.task1013;

/*
Конструкторы класса Human
*/

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static void main(String[] args) {
    }

    public static class Human {
        // Напишите тут ваши переменные и конструкторы
        private String name;
        private int age;
        private boolean sex;
        private Human father;
        private Human mather;
        private List<Human> children;

        //Есть все данные
        public Human(String name, int age, boolean sex, Human father, Human mather, List<Human> children) {
            this.name = name;
            this.age = age;
            this.sex = sex;
            this.father = father;
            this.mather = mather;
            this.children = children;
        }

        //Нет детей
        public Human(String name, int age, boolean sex, Human father, Human mather) {
            this.name = name;
            this.age = age;
            this.sex = sex;
            this.father = father;
            this.mather = mather;
            this.children = new ArrayList<>();
        }

        //Нет отца или матери
        public Human(String name, int age, boolean sex, Human parent, List<Human> children) {
            this.name = name;
            this.age = age;
            this.sex = sex;
            if (parent.sex) {
                father = parent;
                mather = null;
            } else {
                father = null;
                mather = parent;
            }
            this.children = children;
        }

        //Нет ни отца, ни матери
        public Human(String name, int age, boolean sex, List<Human> children) {
            this.name = name;
            this.age = age;
            this.sex = sex;
            this.father = null;
            this.mather = null;
            this.children = children;
        }

        //Нет отца или матери, нет детей
        public Human(String name, int age, boolean sex, Human parent) {
            this.name = name;
            this.age = age;
            this.sex = sex;
            if (parent.sex) {
                father = parent;
                mather = null;
            } else {
                father = null;
                mather = parent;
            }
            this.children = new ArrayList<>();
        }

        //Нет ни отца, ни матери, ни детей
        public Human(String name, int age, boolean sex) {
            this.name = name;
            this.age = age;
            this.sex = sex;
            this.father = null;
            this.mather = null;
            this.children = new ArrayList<>();
        }

        //Не известен возраст
        public Human(String name, boolean sex, Human father, Human mather, List<Human> children) {
            this.name = name;
            this.age = 0;
            this.sex = sex;
            this.father = father;
            this.mather = mather;
            this.children = children;
        }

        //Не известен возраст, нет детей
        public Human(String name, boolean sex, Human father, Human mather) {
            this.name = name;
            this.age = 0;
            this.sex = sex;
            this.father = father;
            this.mather = mather;
            this.children = new ArrayList<>();
        }

        //Не известен возраст, нет родителей, нет детей
        public Human(String name, boolean sex, Human mather) {
            this.name = name;
            this.age = 0;
            this.sex = sex;
            this.father = null;
            this.mather = null;
            this.children = new ArrayList<>();
        }

        //Близнец
        public Human(String name, Human twin) {
            this.name = name;
            this.age = twin.age;
            this.sex = twin.sex;
            this.father = twin.father;
            this.mather = twin.mather;
            this.children = twin.children;
        }


    }
}