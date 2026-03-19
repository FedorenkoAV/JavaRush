package com.javarush.task.task35.task3507;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* 
ClassLoader - что это такое?
*/

public class Solution {
    public static void main(String[] args) {
        Set<? extends Animal> allAnimals = getAllAnimals(Solution.class.getProtectionDomain().getCodeSource().getLocation().getPath() + Solution.class.getPackage().getName().replaceAll("[.]", "/") + "/data");
        System.out.println(allAnimals);
    }

    public static Set<? extends Animal> getAllAnimals(String pathToAnimals) {
        Set<Animal> allAnimals = new HashSet<>();
        File[] listFiles = new File(pathToAnimals).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.toString().endsWith(".class")) {
                    continue;
                }
                Animal animal = getAnimal(file.toString());
                if (animal != null) {
                    allAnimals.add(animal);
                }
            }
        }
        return allAnimals;
    }

    private static Animal getAnimal(String pathToAnimal) {
        String pathToAnimalClass = new String(pathToAnimal);
        pathToAnimalClass = pathToAnimalClass.replace('\\', '/');

        int index = pathToAnimalClass.lastIndexOf("/") + 1;
        String className = pathToAnimalClass.substring(index);
        pathToAnimalClass =  pathToAnimalClass.substring(0, index);
        Animal animal = null;
        MyClassLoader myClassLoader = new MyClassLoader(pathToAnimalClass, ClassLoader.getSystemClassLoader());
        try {
            Class<?> clazz = myClassLoader.findClass(className);
            Constructor<?>[] constructors = clazz.getConstructors();
            Constructor<?> noParametrsConstructor = null;
            for (Constructor<?> currentConstructor : constructors) {
                if (currentConstructor.getParameterCount() == 0) {
                    noParametrsConstructor = currentConstructor;
                    break;
                }
            }
            if(noParametrsConstructor == null) {
                return null;
            }
            Class<?>[] interfaces = clazz.getInterfaces();
            boolean isAnimal = false;
            for (Class<?> anInterface : interfaces) {
                if (anInterface.getName().endsWith("Animal")) {
                    isAnimal = true;
                    break;
                }
            }
            if (!isAnimal) {
                return null;
            }
            animal = (Animal) noParametrsConstructor.newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException ignored) {

        }
        return animal;
    }
}
