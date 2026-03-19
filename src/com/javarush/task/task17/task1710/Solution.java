package com.javarush.task.task17.task1710;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/*
CRUD
*/

public class Solution {
    public static List<Person> allPeople = new ArrayList<Person>();

    static {
        allPeople.add(Person.createMale("Иванов Иван", new Date()));  //сегодня родился    id=0
        allPeople.add(Person.createMale("Петров Петр", new Date()));  //сегодня родился    id=2
    }

    public static void main(String[] args) {
        //start here - начни тут
//        for (String arg : args) {
//            System.out.println(arg);
//        }
        switch (args[0]) {
            case "-c":
                if (args.length != 4) {
                    System.out.println("Ошибка в параметре.");
                    break;
                }
                try {
                    String name;
                    Sex sex;
                    Date birthDate;
                    SimpleDateFormat simpleDateFormat;
                    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
                    name = args[1];
                    birthDate = simpleDateFormat.parse(args[3]);
                    switch (args[2]) {
                        case "м":
                        case "М":
                            createPerson(name, Sex.MALE, birthDate);
                            break;
                        case "ж":
                        case "Ж":
                            createPerson(name, Sex.FEMALE, birthDate);
                            break;
                        default:
                            System.out.println("Неверно задан пол.");
                    }
                } catch (ParseException e) {
                    System.out.println("Неправильный формат даты рождения.");
                    break;
                }
                System.out.println(allPeople.size() - 1);
                break;
            case "-u":
                if (args.length != 5) {
                    System.out.println("Ошибка в параметре.");
                    break;
                }
                try {
                    int index;
                    String name;
                    Sex sex;
                    Date birthDate;
                    SimpleDateFormat simpleDateFormat;
                    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
                    index = Integer.parseInt(args[1]);
                    name = args[2];
                    birthDate = simpleDateFormat.parse(args[4]);
                    Person person;
                    switch (args[3]) {
                        case "м":
                        case "М":
                            person = Person.createMale(name, birthDate);
                            allPeople.set(index, person);
                            break;
                        case "ж":
                        case "Ж":
                            person = Person.createFemale(name, birthDate);
                            allPeople.set(index, person);
                            break;
                        default:
                            System.out.println("Неверно задан пол.");
                    }
                } catch (ParseException e) {
                    System.out.println("Неправильный формат даты рождения.");
                    break;
                } catch (IndexOutOfBoundsException | NumberFormatException e) {
                    System.out.println("Неверный индекс.");
                }
                break;
            case "-d":
                if (args.length != 2) {
                    System.out.println("Ошибка в параметре.");
                    break;
                }
                try {
                    int index;
                    Person person;
                    index = Integer.parseInt(args[1]);
                    person = allPeople.get(index);
                    person.setBirthDate(null);
                    person.setName(null);
                    person.setSex(null);
                    allPeople.set(index, person);
                } catch (IndexOutOfBoundsException | NumberFormatException e) {
                    System.out.println("Неверный индекс.");
                }
                break;

            case "-i":
                if (args.length != 2) {
                    System.out.println("Ошибка в параметре.");
                    break;
                }
                try {
                    String result = "";
                    int index = Integer.parseInt(args[1]);
                    Person person = allPeople.get(index);
                    String name = person.getName();
                    Sex sex = person.getSex();
                    result += name + " ";
                    switch (sex) {
                        case MALE:
                            result += "м ";
                            break;
                        case FEMALE:
                            result += "ж ";
                            break;
                    }
                    Date birthDate = person.getBirthDate();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
                    result += simpleDateFormat.format(birthDate);
                    System.out.println(result);
                } catch (IndexOutOfBoundsException | NumberFormatException e) {
                    System.out.println("Неверный индекс.");
                }
                break;
            default:
                System.out.println("Ошибка в параметре.");
                break;
        }

        for (Person person : allPeople) {
            String result = "";
            if (person.getName() == null) result += "null ";
            else result += person.getName() + " ";
            if (person.getSex() == null) result += "null ";
            else {
                switch (person.getSex()) {
                    case MALE:
                        result += "м ";
                        break;
                    case FEMALE:
                        result += "ж ";
                        break;
                }
            }
            if (person.getBirthDate() == null) result += "null";
            else result += new SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH).format(person.getBirthDate());
            System.out.println(result);
        }

    }

    public static void createPerson(String name, Sex sex, Date birthDate) {
        switch (sex) {
            case MALE:
                allPeople.add(Person.createMale(name, birthDate));
                break;
            case FEMALE:
                allPeople.add(Person.createFemale(name, birthDate));
                break;
        }
    }
}