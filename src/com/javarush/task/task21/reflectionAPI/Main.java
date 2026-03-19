package com.javarush.task.task21.reflectionAPI;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {

    public static Cat createCat() {

        Class clazz = null;
        Cat cat = null;
        try {
            clazz = Class.forName("com.javarush.task.task21.reflectionAPI.Cat");
            Class[] catClassParams = {clazz.getConstructors()[0].getParameterTypes()[0], clazz.getConstructors()[0].getParameterTypes()[1]};
            cat = (Cat) clazz.getConstructor(catClassParams).newInstance("Murka", 1);

            //с полем name нам повезло - для него в классе есть setter
            cat.setName("Barsik");

            Field age = clazz.getDeclaredField("age");

            age.setAccessible(true);

            age.set(cat, 6);

            Method sayMeow = clazz.getDeclaredMethod("sayMeow");

            sayMeow.setAccessible(true);

            sayMeow.invoke(cat);
        } catch (InvocationTargetException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        return cat;
    }

    public static Object createObject() throws Exception {

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String className = reader.readLine();

        Class clazz = Class.forName(className);
        Object result = clazz.newInstance();

        return result;
    }

    public static void main(String[] args) throws IOException, IllegalAccessException, ClassNotFoundException, InstantiationException {
        System.out.println(createCat());
    }
}