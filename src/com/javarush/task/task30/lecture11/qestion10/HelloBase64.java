package com.javarush.task.task30.lecture11.qestion10;

import java.util.Base64;

public class HelloBase64 {
    public static void main(String[] args) {
        String msg = "Hello, Base64!";
        Base64.Encoder enc = Base64.getEncoder();//получаем енкодер(кодировщик)
        String s = enc.encodeToString(msg.getBytes());
        System.out.println(s);
        byte[] encbytes = enc.encode(msg.getBytes());
        for (int i = 0; i < encbytes.length; i++) {
            System.out.printf("%c", (char) encbytes[i]);
            if (i != 0 && i % 4 == 0)
                System.out.print(' ');
        }
        System.out.println();
        Base64.Decoder dec = Base64.getDecoder();//получаем декодер(декодировщик)
        byte[] decbytes = dec.decode(encbytes);
        System.out.println(new String(decbytes));
    }
}
