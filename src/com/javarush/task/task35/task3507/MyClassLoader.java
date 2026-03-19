package com.javarush.task.task35.task3507;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MyClassLoader extends ClassLoader {
    /**
     * Путь до директории с модулями.
     */
    private final String pathToBin;

    public MyClassLoader(String pathToBin, ClassLoader parent) {
        super(parent);
        this.pathToBin = pathToBin;
    }

    @Override
    protected Class<?> findClass(String className) {
        try {
            byte[] b = Files.readAllBytes(Paths.get(pathToBin + className));
            return defineClass(null, b, 0, b.length);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
