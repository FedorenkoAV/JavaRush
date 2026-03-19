package com.javarush.task.task22.lecture17.qestion05;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        Map<String, Charset> stringCharsetSortedMap = Charset.availableCharsets();
        System.out.println(stringCharsetSortedMap);
        byte[] bytes = {(byte) 0xD4, (byte) 0xC5, (byte) 0xC4, (byte) 0xDF};
        String s = new String(bytes, "Windows-1251");
        System.out.println(s);

        byte[] bytes2 = s.getBytes("Windows-1251");
        for (byte b : bytes2) {
            System.out.print(String.format("%02x, ", b).toUpperCase());
        }
        System.out.println();
    }
}
