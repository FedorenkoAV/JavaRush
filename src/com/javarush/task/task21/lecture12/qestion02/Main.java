package com.javarush.task.task21.lecture12.qestion02;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;

public class Main {
    public static void main(String[] args) {
        URL website = null;
        try {
            website = new URL("https://javarush.ru/");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        if (website == null) {
            return;
        }

        try (InputStream inputStream = website.openStream();
             FileOutputStream fos = new FileOutputStream("javarush.html");
             ReadableByteChannel readableByteChannel = Channels.newChannel(inputStream);
             FileChannel fileChannel = fos.getChannel()) {
            fileChannel.transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            //transferFrom() сможет за один раз прочитать файл размером не более 16МБ
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
