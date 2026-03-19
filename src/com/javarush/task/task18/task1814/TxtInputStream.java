package com.javarush.task.task18.task1814;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

/*
UnsupportedFileName

.\2.JavaCore\src\com\javarush\task\task18\task1814\2.txt

*/

public class TxtInputStream extends FileInputStream {

    public TxtInputStream(String fileName) throws UnsupportedFileNameException, IOException {
        super(fileName);
        if (!fileName.endsWith(".txt")) {
            super.close();
            throw new UnsupportedFileNameException();
        }

    }

    public static void main(String[] args) {
//        try {
//            TxtInputStream inputStream = new TxtInputStream(".\\2.JavaCore\\src\\com\\javarush\\task\\task18\\task1814\\2.txt");
//            System.out.println("Файл был успешно открыт.");
//            if (inputStream.available() > 0) {
//                byte[] bytes = new byte[inputStream.available()];
//                int count = inputStream.read(bytes);
//
//                System.out.println(Arrays.toString(bytes));
//            }
//
//            inputStream.close();
//            System.out.println("Файл был успешно закрыт.");
//        } catch (FileNotFoundException e) {
//            System.out.println("Ошибка. Файл не найден.");
//            //e.printStackTrace();
//        } catch (IOException e) {
//            System.out.println("Ошибка ввода-вывода.");
//            //e.printStackTrace();
//        } catch (UnsupportedFileNameException e) {
//            System.out.println("Неподдерживаемое расширение имени файла.");
//            //e.printStackTrace();
//        }
    }
}