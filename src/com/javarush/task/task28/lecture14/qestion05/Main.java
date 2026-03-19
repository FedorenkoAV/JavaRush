package com.javarush.task.task28.lecture14.qestion05;

public class Main {
    public static void main(String[] args) {
        TaskQueue taskQueue = new TaskQueue(); //создаем пустое хранилище заданий
        MyThreadPool myThreadPool = new MyThreadPool(taskQueue);//создаем пул работников workers и стартуем их
        Producer producer = new Producer(taskQueue);
        new Thread(producer).start();//генерируем задания и складываем их в consumer

    }
}
