package com.javarush.task.task31.task3105;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* 
Добавление файла в архив
*/

public class Solution {
    public static void main(String[] args) {

        //args = new String[]{"d:\\Temp\\result.mp4", "d:\\Temp\\test.zip"};

        String[] split = args[0].split("\\\\");
        String newFileName = "new\\" + split[split.length - 1];
        Map<String, ByteArrayOutputStream> zipMap = new HashMap<>();
        //Читаем содержимое zip файла и складываем в мапу
        try (FileInputStream fis = new FileInputStream(args[1])) {
            try (ZipInputStream zis = new ZipInputStream(fis)) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {
                    if(!entry.getName().equals(newFileName)) {
                        ByteArrayOutputStream content = getContent(zis);
                        zipMap.put(entry.getName(), content);
                    }
                    zis.closeEntry();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException");
        } catch (IOException e) {
            System.out.println("IOException");
        }

        //Собираем архив из мапы
        try (FileOutputStream zipFile = new FileOutputStream(args[1])) {
            try (ZipOutputStream zip = new ZipOutputStream(zipFile)) {
                zip.putNextEntry(new ZipEntry(newFileName));
                Files.copy(Paths.get(args[0]), zip);
                zip.closeEntry();
                for (Map.Entry<String, ByteArrayOutputStream> zipMapEntry : zipMap.entrySet()) {
                    String zipFileName = zipMapEntry.getKey();
                    ZipEntry zipEntry = new ZipEntry(zipFileName);
                    zip.putNextEntry(zipEntry);
                    ByteArrayOutputStream cnt = zipMapEntry.getValue();
                    cnt.writeTo(zip);
                    zip.closeEntry();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static ByteArrayOutputStream getContent(InputStream fis) {
        byte[] buffer = new byte[2048];
        int count;
        try (ByteArrayOutputStream content = new ByteArrayOutputStream()) {
            while ((count = fis.read(buffer)) != -1) {
                content.write(buffer, 0, count);
            }
            return content;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
