package com.javarush.task.task31.task3113;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* 
Что внутри папки?
*/

public class Solution extends SimpleFileVisitor<Path> {

    private final AtomicInteger totalDirs;
    private final AtomicInteger totalFiles;
    private final AtomicLong totalBytes;

    public Solution() {
        this.totalDirs = new AtomicInteger(-1);
        this.totalFiles = new AtomicInteger();
        this.totalBytes = new AtomicLong();
    }


    public AtomicInteger getTotalDirs() {
        return totalDirs;
    }

    public AtomicInteger getTotalFiles() {
        return totalFiles;
    }

    public AtomicLong getTotalBytes() {
        return totalBytes;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String readLine = reader.readLine();
        Path path = Paths.get(readLine);
        if (!Files.isDirectory(path)) {
            System.out.println(path.toAbsolutePath() + " - не папка");
            return;
        }
        final Solution solution = new Solution();
        Files.walkFileTree(path, solution);
        System.out.println("Всего папок - " + solution.getTotalDirs());
        System.out.println("Всего файлов - " + solution.getTotalFiles());
        System.out.println("Общий размер - " + solution.getTotalBytes());
    }

    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
        totalFiles.incrementAndGet();
        totalBytes.addAndGet(Files.size(file));
        return super.visitFile(file, attrs);
    }

    @Override
    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
        totalDirs.incrementAndGet();
        return super.preVisitDirectory(dir, attrs);
    }
}
