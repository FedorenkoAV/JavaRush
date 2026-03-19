package com.javarush.task.task31.task3106;

import java.io.*;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* 
Разархивируем файл
*/

public class Solution {
    public static void main(String[] args) throws IOException {
        //args = new String[]{"d:\\Temp\\result.mp4", "d:\\Temp\\test.zip.003", "d:\\Temp\\test.zip.001", "d:\\Temp\\test.zip.004", "d:\\Temp\\test.zip.002"};
//        args = new String[]{"d:\\Temp\\result.mp4", "d:\\Temp\\test.zip"};

        List<BufferedInputStream> fisList = Arrays.stream(args)
                .skip(1)
                .sorted()
                .map(s -> {
                    try {
                        return new BufferedInputStream(new FileInputStream(s));
                    } catch (FileNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                })
                .collect(Collectors.toList());

        ZipInputStream zis = new ZipInputStream(new SequenceInputStream(Collections.enumeration(fisList)));
        BufferedOutputStream fos = new BufferedOutputStream(new FileOutputStream(args[0]));
        ZipEntry zipEntry;
        while ((zipEntry = zis.getNextEntry()) != null) {
            // распаковка
            byte[] buffer = new byte[2048];
            int count;
            while ((count = zis.read(buffer)) > 0) {
                fos.write(buffer, 0, count);
            }
            fos.flush();
            zis.closeEntry();
        }
        fos.close();
        zis.close();
    }
}
