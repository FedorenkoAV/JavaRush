package com.javarush.task.task20.task2022;

import java.io.*;

/*
Переопределение сериализации в потоке
*/

public class Solution implements Serializable, AutoCloseable {
    transient private FileOutputStream stream;
    private String fileName;

    public Solution(String fileName) throws FileNotFoundException {
        this.fileName = fileName;
        this.stream = new FileOutputStream(fileName);
    }

    public void writeObject(String string) throws IOException {
        stream.write(string.getBytes());
        stream.write("\n".getBytes());
        stream.flush();
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        //out.close();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.stream = new FileOutputStream(fileName, true);
        //in.close();
    }

    @Override
    public void close() throws Exception {
        System.out.println("Closing everything!");
        stream.close();
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        try (Solution solution = new Solution("myFile.txt")) {
            solution.writeObject("Test string.");

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("serFile.dat"))) {
                oos.writeObject(solution);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Solution solution2;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("serFile.dat"))) {
            solution2 = (Solution) ois.readObject();
            solution2.writeObject("Test string2.");
        }



    }
}






























