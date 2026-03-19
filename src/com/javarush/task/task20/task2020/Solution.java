package com.javarush.task.task20.task2020;

import java.io.*;
import java.util.logging.Logger;

/*
Сериализация человека

Идея в том, что имея параметризованный конструктор Person(...) восстановление объекта может быть выполнено с
использованием этого конструктора =)
То есть вначале загружается легковесный сериализованный "огрызок" с минимально необходимым набором полей/данных,
а уже затем, если нужно, объект окончательно восстанавливается путем инициализации new Person(...) со всеми
необходимыми параметрами, взятыми из загруженной заготовки.
Например, вот так:
// recovering the person
Person loadedPersonStub = (Person) objectInputStream.readObject();
Person reconstructedPerson = new Person(
              loadedPersonStub.firstName,
              loadedPersonStub.lastName,
              loadedPersonStub.country,
              loadedPersonStub.sex
);

Ну, и вызвав что-нибудь наподобие
System.out.println(
              reconstructedPerson.greetingString +
              reconstructedPerson.fullName
);

можно убедиться, что (OMG) отмеченное как transient поле final String greetingString успешно инициализировалось в
восстановленном объекте (что очевидно) =)

*/

public class Solution {

    public static class Person implements Serializable{
        String firstName;
        String lastName;
        transient String fullName;
        transient final String greeting;
        String country;
        Sex sex;
        transient PrintStream outputStream;
        transient Logger logger;

        Person(String firstName, String lastName, String country, Sex sex) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.fullName = String.format("%s, %s", lastName, firstName);
            this.greeting = "Hello, ";
            this.country = country;
            this.sex = sex;
            this.outputStream = System.out;
            this.logger = Logger.getLogger(String.valueOf(Person.class));
        }
    }

    enum Sex {
        MALE,
        FEMALE
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Person pers1 = new Person("Artem","Geek","Russia",Sex.MALE);
        System.out.println(pers1);
        ByteArrayOutputStream bot = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bot);
        oos.writeObject(pers1);
        ByteArrayInputStream bit = new ByteArrayInputStream(bot.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bit);
        Person pers2 = (Person)ois.readObject();
        System.out.println(pers2);
    }
}






























