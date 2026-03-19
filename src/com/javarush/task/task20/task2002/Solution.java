package com.javarush.task.task20.task2002;

import java.io.*;
import java.util.*;

/*
Читаем и пишем в файл: JavaRush
*/

public class Solution {
    public static void main(String[] args) {
        //you can find your_file_name.tmp in your TMP directory or adjust outputStream/inputStream according to your file's actual location
        //вы можете найти your_file_name.tmp в папке TMP или исправьте outputStream/inputStream в соответствии с путем к вашему реальному файлу
        try {
            File yourFile = File.createTempFile("your_file_name", null);
            OutputStream outputStream = new FileOutputStream(yourFile);
            InputStream inputStream = new FileInputStream(yourFile);

            JavaRush javaRush = new JavaRush();
            //initialize users field for the javaRush object here - инициализируйте поле users для объекта javaRush тут
            User user0 = new User();

            User user1 = new User();
//            user1.setFirstName("Иван");
            user1.setLastName("Иванов");
            user1.setBirthDate(new GregorianCalendar(1970, Calendar.APRIL, 10).getTime());
            user1.setCountry(User.Country.RUSSIA);
            user1.setMale(true);

            User user2 = new User();
            user2.setFirstName("Семён");
//            user2.setLastName("Семёнов");
            user2.setBirthDate(new GregorianCalendar(1971, Calendar.AUGUST, 11).getTime());
            user2.setCountry(User.Country.UKRAINE);
            user2.setMale(true);

            User user3 = new User();
            user3.setFirstName("Петр");
            user3.setLastName("Петров");
//            user3.setBirthDate(new GregorianCalendar(1972, Calendar.MAY, 12).getTime());
            user3.setCountry(User.Country.OTHER);
            user3.setMale(true);

            User user4 = new User();
            user4.setFirstName("Сидор");
            user4.setLastName("Сидоров");
            user4.setBirthDate(new GregorianCalendar(1973, Calendar.MARCH, 13).getTime());
//            user4.setCountry(User.Country.RUSSIA);
            user4.setMale(true);

            User user5 = new User();
            user5.setFirstName("Светлана");
            user5.setLastName("Кузнецова");
            user5.setBirthDate(new GregorianCalendar(1974, Calendar.JANUARY, 14).getTime());
            user5.setCountry(User.Country.UKRAINE);
//            user5.setMale(false);

            User user6 = new User();
            user6.setFirstName("Наталья");
            user6.setLastName("Соколова");
            user6.setBirthDate(new GregorianCalendar(1975, Calendar.FEBRUARY, 15).getTime());
            user6.setCountry(User.Country.OTHER);
            user6.setMale(false);

            javaRush.users.add(user0);
            javaRush.users.add(user1);
            javaRush.users.add(user2);
            javaRush.users.add(user3);
            javaRush.users.add(user4);
            javaRush.users.add(user5);
            javaRush.users.add(user6);

            javaRush.save(outputStream);
            outputStream.flush();

            JavaRush loadedObject = new JavaRush();
            loadedObject.load(inputStream);
            //here check that the javaRush object is equal to the loadedObject object - проверьте тут, что javaRush и loadedObject равны
            if(loadedObject.equals(javaRush)) {
                System.out.println("Полное совпадение.");
            } else {
                System.out.println("Это разные люди");
            }
            outputStream.close();
            inputStream.close();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Oops, something is wrong with my file");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Oops, something is wrong with the save/load method");
        }
    }

    public static class JavaRush {
        public List<User> users = new ArrayList<>();

        public void save(OutputStream outputStream) throws Exception {
            //implement this method - реализуйте этот метод
            PrintWriter writer = new PrintWriter(outputStream);
            for (User user : users) {
                user.save(writer);
            }
        }

        public void load(InputStream inputStream) throws Exception {
            //implement this method - реализуйте этот метод
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            users = new ArrayList<>();
            while (reader.ready()) {
                User user = new User();
                user.load(reader);
                users.add(user);
            }
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            JavaRush javaRush = (JavaRush) o;

            return users != null ? users.equals(javaRush.users) : javaRush.users == null;

        }

        @Override
        public int hashCode() {
            return users != null ? users.hashCode() : 0;
        }
    }
}






























