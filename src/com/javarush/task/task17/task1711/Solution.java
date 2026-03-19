package com.javarush.task.task17.task1711;



import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/*
CRUD 2
*/

public class Solution {
    public static volatile List<Person> allPeople = new ArrayList<Person>();

    static {
        allPeople.add(Person.createMale("Иванов Иван", new Date()));  //сегодня родился    id=0
        allPeople.add(Person.createMale("Петров Петр", new Date()));  //сегодня родился    id=2
        allPeople.add(Person.createMale("Сидоров Василий", new Date()));  //сегодня родился    id=2
        allPeople.add(Person.createMale("Васичкин Илья", new Date()));  //сегодня родился    id=3
        allPeople.add(Person.createFemale("Симакина Алла", new Date()));  //сегодня родился    id=4
    }

    public static void main(String[] args) {
        //start here - начни тут
//        for (String arg : args) {
//            System.out.println(arg);
//        }
        int argsIndex = 1;
        switch (args[0]) {
            // -c Миронов м 25/03/1999 Миронова м 15/07/2002 Козлюк м 11/11/2011
            case "-c":
                synchronized (allPeople) {
                    if ((args.length - 1) % 3 != 0) {
                        System.out.println("Ошибка в параметре.");
                        break;
                    }
                    while (argsIndex < args.length) {

                        try {
                            String name;
                            Sex sex;
                            Date birthDate;
                            SimpleDateFormat simpleDateFormat;
                            simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
                            name = args[argsIndex];
                            birthDate = simpleDateFormat.parse(args[argsIndex + 2]);

                            switch (args[argsIndex + 1]) {
                                case "м":
                                case "М":
                                    allPeople.add(Person.createMale(name, birthDate));
                                    break;
                                case "ж":
                                case "Ж":
                                    allPeople.add(Person.createFemale(name, birthDate));
                                    break;
                                default:
                                    System.out.println("Неверно задан пол.");
                            }

                        } catch (ParseException e) {
                            System.out.println("Неправильный формат даты рождения.");
                            break;
                        }
                        System.out.println(allPeople.size() - 1);
                        argsIndex += 3;

                    }
                }
                break;

            // -u 2 Миронов м 25/03/1999 3 Миронова м 15/07/2002 4 Козлюк м 11/11/2011
            case "-u":
                synchronized (allPeople) {
                    if ((args.length - 1) % 4 != 0) {
                        System.out.println("Ошибка в параметре.");
                        break;
                    }
                    while (argsIndex < args.length) {
                        try {
                            int index;
                            String name;
                            Sex sex;
                            Date birthDate;
                            SimpleDateFormat simpleDateFormat;
                            simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
                            index = Integer.parseInt(args[argsIndex]);
                            name = args[argsIndex + 1];
                            birthDate = simpleDateFormat.parse(args[argsIndex + 3]);
                            Person person;
                            switch (args[argsIndex + 2]) {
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
                        argsIndex += 4;
                    }
                }
                break;

            // -d 2 3 4
            case "-d":
                synchronized (allPeople) {
                    if (args.length < 2) {
                        System.out.println("Ошибка в параметре.");
                        break;
                    }
                    while (argsIndex < args.length) {
                        try {
                            int index;
                            Person person;
                            index = Integer.parseInt(args[argsIndex]);
                            person = allPeople.get(index);
                            person.setBirthDate(null);
                            person.setName(null);
                            person.setSex(null);
                            allPeople.set(index, person);
                        } catch (IndexOutOfBoundsException | NumberFormatException e) {
                            System.out.println("Неверный индекс.");
                        }
                        argsIndex++;
                    }
                }
                break;

            // -i 2 3 4
            case "-i":
                synchronized (allPeople) {
                    if (args.length < 2) {
                        System.out.println("Ошибка в параметре.");
                        break;
                    }
                    while (argsIndex < args.length) {
                        try {
                            String result = "";
                            int index = Integer.parseInt(args[argsIndex]);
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
                        argsIndex++;
                    }
                }
                break;
            default:
                System.out.println("Ошибка в параметре.");
                break;
        }

        System.out.println();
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
}
