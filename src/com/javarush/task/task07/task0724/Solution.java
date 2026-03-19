package com.javarush.task.task07.task0724;

/*
Семейная перепись
*/

public class Solution {
    public static void main(String[] args) {
        // напишите тут ваш код
        Human grandFather1 = new Human("Всеволод", true, 1912);
        Human grandMother1 = new Human("Антонина", false, 1910);
        Human grandFather2 = new Human("Степен", true, 1908);
        Human grandMother2 = new Human("Вера", false, 1929);
        Human father = new Human("Владимир", true, 1952, grandFather1, grandMother1);
        Human mother = new Human("Валентина", false, 1955, grandFather2, grandMother2);
        Human child1 = new Human("Александр", true, 1979, father, mother);
        Human child2 = new Human("Евгений", true, 1987, father, mother);
        Human child3 = new Human("Анна", false, 1990, father, mother);

        System.out.println(grandFather1.toString());
        System.out.println(grandMother1.toString());
        System.out.println(grandFather2.toString());
        System.out.println(grandMother2.toString());
        System.out.println(father.toString());
        System.out.println(mother.toString());
        System.out.println(child1.toString());
        System.out.println(child2.toString());
        System.out.println(child3.toString());
    }

    public static class Human {
        // напишите тут ваш код
        private String name;
        private boolean sex;
        private int age;
        private Human father;
        private Human mother;

        public Human (String name, boolean sex, int age, Human father, Human mother) {
            this.name = name;
            this.sex = sex;
            this.age = age;
            this.father = father;
            this.mother = mother;
        }
        public Human (String name, boolean sex, int age) {
            this (name, sex, age, null, null);
        }

        public String toString() {
            String text = "";
            text += "Имя: " + this.name;
            text += ", пол: " + (this.sex ? "мужской" : "женский");
            text += ", возраст: " + this.age;

            if (this.father != null) {
                text += ", отец: " + this.father.name;
            }

            if (this.mother != null) {
                text += ", мать: " + this.mother.name;
            }

            return text;
        }
    }
}