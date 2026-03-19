package com.javarush.task.task31.task3110;

import com.javarush.task.task31.task3110.exception.PathIsNotFoundException;
import com.javarush.task.task31.task3110.exception.WrongZipFileException;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

/* ZipFileManager - менеджер архива.
 * Он совершает операции над файлом архива (файлом, который будет храниться на диске и иметь расширение zip).
 */
public class ZipFileManager {

    private Path zipFile; //хранит полный (абсолютный) путь к архиву

    public ZipFileManager(Path zipFile) {
        this.zipFile = zipFile;
    }

    //Метода createZip(Path source) архивирует файл, заданный переменной source
    public void createZip(Path source) throws Exception {
        // Проверяем, существует ли директория, где будет создаваться архив
        // При необходимости создаем ее
        if (!Files.exists(zipFile.getParent())) {
            Files.createDirectories(zipFile.getParent());
        }
        if (Files.isRegularFile(source)) {
            // Если архивируем отдельный файл, то нужно получить его директорию и имя
            // Создаем zip поток
            try (ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(zipFile))) {
                addNewZipEntry(zipOutputStream, source.getParent(), source.getFileName());
            }
        } else if (Files.isDirectory(source)) {
            // Если архивируем директорию, то нужно получить список файлов в ней
            List<Path> fileNames = new FileManager(source).getFileList();
            // Создаем zip поток
            try (ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(zipFile))) {
                // Добавляем каждый файл в архив
                for (Path fileName : fileNames) {
                    addNewZipEntry(zipOutputStream, source, fileName);
                }
            }
        } else {
            // Если переданный source не директория и не файл, бросаем исключение
            throw new PathIsNotFoundException();
        }
    }

    private void addNewZipEntry(ZipOutputStream zipOutputStream, Path filePath, Path fileName) throws Exception {
        try (InputStream inputStream = Files.newInputStream(filePath.resolve(fileName))) {
            ZipEntry zipEntry = new ZipEntry(fileName.toString());
            zipOutputStream.putNextEntry(zipEntry);
            copyData(inputStream, zipOutputStream);
        }
        zipOutputStream.closeEntry();
    }

    private void copyData(InputStream in, OutputStream out) throws Exception {
        byte[] buffer = new byte[1000];
        int len;
        while ((len = in.read(buffer)) > 0) {
            out.write(buffer, 0, len);
        }
    }

    //Метод getFilesList() возвращает список файлов в архиве, вернее список свойств этих файлов.
    public List<FileProperties> getFilesList() throws Exception {
        // Проверяем существует ли zip файл
        if (!Files.isRegularFile(zipFile)) {
            throw new WrongZipFileException();
        }
        List<FileProperties> filePropertiesList = new ArrayList<>();
        try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipFile))) {
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                // Поля "размер" и "сжатый размер" не известны, пока элемент не будет прочитан
                // Давайте вычитаем его в какой-то выходной поток
                copyData(zipInputStream, new ByteArrayOutputStream());
                FileProperties fileProperties = new FileProperties(zipEntry.getName(), zipEntry.getSize(), zipEntry.getCompressedSize(), zipEntry.getMethod());
                filePropertiesList.add(fileProperties);
            }
        }
        return filePropertiesList;
    }

    //Path outputFolder - это путь, куда мы будем распаковывать наш архив.
    public void extractAll(Path outputFolder) throws Exception {
        // Проверяем существует ли zip файл
        if (!Files.isRegularFile(zipFile)) {
            throw new WrongZipFileException();
        }
        // Создаем директорию вывода, если она не существует
        if (Files.notExists(outputFolder)) {
            Files.createDirectories(outputFolder);
        }
        try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipFile));
        ) {
            // Проходимся по содержимому zip потока (файла)
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                // Создаем необходимые директории
                Path newFilePath = Paths.get(outputFolder.toString(), zipEntry.getName());
                Files.createDirectories(newFilePath.getParent());
                Path filePath = Files.createFile(newFilePath);
                try (OutputStream outputStream = Files.newOutputStream(filePath)) {
                    copyData(zipInputStream, outputStream);
                }
            }
            zipInputStream.closeEntry();
        }
    }

    public void removeFiles(List<Path> pathList) throws Exception {
        // Проверяем существует ли zip файл
        if (!Files.isRegularFile(zipFile)) {
            throw new WrongZipFileException();
        }
        // Создаем временный файл
        Path tempFile = Files.createTempFile(Long.toString(new Date().getTime()), ".zip");
        try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipFile));
             ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(tempFile))) {
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                String fileName = zipEntry.getName();
                if (pathList.contains(Paths.get(fileName))) {
                    ConsoleHelper.writeMessage(String.format("Файл %s удалён из архива.", fileName));
                } else {
                    zipOutputStream.putNextEntry(zipEntry);
                    copyData(zipInputStream, zipOutputStream);
                }
            }
            zipInputStream.closeEntry();
            zipOutputStream.closeEntry();
        }
        // Перемещаем временный файл на место оригинального
        Files.move(tempFile, zipFile, REPLACE_EXISTING);
    }

    public void removeFile(Path path) throws Exception {
        removeFiles(Collections.singletonList(path));
    }

    public void addFiles(List<Path> absolutePathList) throws Exception {
        // Проверяем существует ли zip файл
        if (!Files.isRegularFile(zipFile)) {
            throw new WrongZipFileException();
        }
        // Создаем временный файл
        Path tempFile = Files.createTempFile(Long.toString(new Date().getTime()), ".zip");
        try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipFile));
             ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(tempFile))) {
            ZipEntry zipEntry;
            List<String> fileNameList = new ArrayList<>();//список файлов уже содержащихся в архиве
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                zipOutputStream.putNextEntry(zipEntry);
                copyData(zipInputStream, zipOutputStream);
                fileNameList.add(zipEntry.getName());
            }
            zipInputStream.closeEntry();
            zipOutputStream.closeEntry();
            // Архивируем новые файлы
            for (Path addFile : absolutePathList) {
                if (!Files.exists(addFile) && !Files.isRegularFile(addFile)) {
                    throw new PathIsNotFoundException();
                }
                if(fileNameList.contains(addFile.getFileName().toString())) {
                    ConsoleHelper.writeMessage(String.format("файл %s уже есть в архиве.", addFile));
                } else {
                    addNewZipEntry(zipOutputStream, addFile.getParent(), addFile.getFileName());
                    ConsoleHelper.writeMessage(String.format("файл %s добавлен в архив.", addFile));
                }
            }
        }
        // Перемещаем временный файл на место оригинального
        Files.move(tempFile, zipFile, REPLACE_EXISTING);
    }

    public void addFile(Path absolutePath) throws Exception {
        addFiles(Collections.singletonList(absolutePath));
    }
}






























