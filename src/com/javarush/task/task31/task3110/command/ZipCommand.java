package com.javarush.task.task31.task3110.command;

import com.javarush.task.task31.task3110.ConsoleHelper;
import com.javarush.task.task31.task3110.ZipFileManager;

import java.nio.file.Path;
import java.nio.file.Paths;

public abstract class ZipCommand implements Command {

    public ZipFileManager getZipFileManager() throws Exception {
        ConsoleHelper.writeMessage("Введите полный путь к файлу архива (к zip файлу): ");
        String fileName = ConsoleHelper.readString();
        if (!fileName.endsWith(".zip")) {
            fileName = fileName.concat(".zip");
        }
        Path zipPath = Paths.get(fileName);
        return new ZipFileManager(zipPath);
    }
}





















