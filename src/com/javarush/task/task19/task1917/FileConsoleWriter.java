package com.javarush.task.task19.task1917;

import java.io.File;
import java.io.FileDescriptor;
import java.io.FileWriter;
import java.io.IOException;

/*
Свой FileWriter
*/

public class FileConsoleWriter{
    private FileWriter fileWriter;

    public FileConsoleWriter(String fileName) throws IOException {
        fileWriter = new FileWriter(fileName);
    }
    public FileConsoleWriter(String fileName, boolean append) throws IOException {
        fileWriter = new FileWriter(fileName, append);
    }
    public FileConsoleWriter(File file) throws IOException {
        fileWriter = new FileWriter(file);
    }
    public FileConsoleWriter(File file, boolean append) throws IOException {
        fileWriter = new FileWriter(file, append);
    }
    public FileConsoleWriter(FileDescriptor fd) throws IOException {
        fileWriter = new FileWriter(fd);
    }

    public void write(char[] cbuf, int off, int len) throws IOException {
        if (off >= 0 && off <= cbuf.length && len >= 0 && off + len <= cbuf.length && off + len >= 0) {
            if (len != 0) {
                for(int i = off; i < off + len; i++) {
                    System.out.print(cbuf[i]);
                }
            }
        } else {
            throw new IndexOutOfBoundsException();
        }
        fileWriter.write(cbuf, off, len);
    }
    public void write(int c) throws IOException {
        fileWriter.write(c);
        System.out.print((char)c);
    }
    public void write(String str) throws IOException {
        fileWriter.write(str);
        System.out.print(str);
    }
    public void write(String str, int off, int len) throws IOException {
        fileWriter.write(str, off, len);
        if (off >= 0 && off <= str.length() && len >= 0 && off + len <= str.length() && off + len >= 0) {
            if (len != 0) {
                System.out.print(str.substring(off, off + len));
            }
        }
    }
    public void write(char[] cbuf) throws IOException {
        fileWriter.write(cbuf);
        for (char ch : cbuf) {
            System.out.print(ch);
        }
    }

    public void close() throws IOException {
        fileWriter.close();
    }

    public static void main(String[] args) throws IOException {
//        FileConsoleWriter fileConsoleWriter = new FileConsoleWriter("C:/Users/139/YandexDisk/JavaProjects/JavaRushTasks/2.JavaCore/src/com/javarush/task/task19/task1917/1.txt.txt", true);
//        fileConsoleWriter.write('a');
//        fileConsoleWriter.write("\r\n");
//        fileConsoleWriter.write("String");
//        fileConsoleWriter.write("\r\n");
//        fileConsoleWriter.write(98);
//        fileConsoleWriter.write("\r\n");
//        fileConsoleWriter.write(new char[]{'q','w','e','r','t','y','u','i','o','p'}, 4, 2);
//        fileConsoleWriter.write("\r\n");
//        fileConsoleWriter.write("String", 3, 2);
//        fileConsoleWriter.write("\r\n");
//        fileConsoleWriter.write(new char[]{'q','w','e','r','t','y'});
//        fileConsoleWriter.write("\r\n");
//        fileConsoleWriter.close();
    }
}






























