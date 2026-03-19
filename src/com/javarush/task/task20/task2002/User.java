package com.javarush.task.task20.task2002;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.Date;

public class User {
    private String firstName;
    private String lastName;
    private Date birthDate;
    private boolean isMale;
    private Country country;

    public void save(PrintWriter writer) throws Exception {
        String isFirstNamePresent = firstName != null ? "yes" : "no";
        writer.println(isFirstNamePresent);
        writer.flush();

        if (firstName != null) {
            writer.println(firstName);
        }
        writer.flush();

        String isLastNamePresent = lastName != null ? "yes" : "no";
        writer.println(isLastNamePresent);
        writer.flush();

        if (lastName != null) {
            writer.println(lastName);
        }
        writer.flush();

        String isBirthDatePresent = birthDate != null ? "yes" : "no";
        writer.println(isBirthDatePresent);
        writer.flush();

        if (birthDate != null) {
            writer.println(birthDate.getTime());
        }
        writer.flush();

        writer.println(isMale);
        writer.flush();

        String isCountryPresent = country != null ? "yes" : "no";
        writer.println(isCountryPresent);
        writer.flush();

        if (country != null) {
            writer.println(country);
        }
        writer.flush();
    }

    public void load(BufferedReader reader) throws Exception {
        String isFirstNamePresent = reader.readLine();
        if (isFirstNamePresent.equals("yes")) {
            firstName = reader.readLine();
        }
        String isLastNamePresent = reader.readLine();
        if (isLastNamePresent.equals("yes")) {
            lastName = reader.readLine();
        }
        String isBirthDatePresent = reader.readLine();
        if (isBirthDatePresent.equals("yes")) {
            birthDate = new Date(Long.parseLong(reader.readLine()));
        }
        isMale = Boolean.parseBoolean(reader.readLine());
        String isCountryPresent = reader.readLine();
        if (isCountryPresent.equals("yes")) {
            country = Country.valueOf(reader.readLine());
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public boolean isMale() {
        return isMale;
    }

    public void setMale(boolean male) {
        isMale = male;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public static enum Country {
        UKRAINE("Ukraine"),
        RUSSIA("Russia"),
        OTHER("Other");

        private String name;

        private Country(String name) {
            this.name = name;
        }

        public String getDisplayName() {
            return this.name;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;

        if (isMale != user.isMale) return false;
        if (firstName != null ? !firstName.equals(user.firstName) : user.firstName != null) return false;
        if (lastName != null ? !lastName.equals(user.lastName) : user.lastName != null) return false;
        if (birthDate != null ? !birthDate.equals(user.birthDate) : user.birthDate != null) return false;
        return country == user.country;

    }

    @Override
    public int hashCode() {
        int result = firstName != null ? firstName.hashCode() : 0;
        result = 31 * result + (lastName != null ? lastName.hashCode() : 0);
        result = 31 * result + (birthDate != null ? birthDate.hashCode() : 0);
        result = 31 * result + (isMale ? 1 : 0);
        result = 31 * result + (country != null ? country.hashCode() : 0);
        return result;
    }
}






























