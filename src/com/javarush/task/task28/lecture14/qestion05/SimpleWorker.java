package com.javarush.task.task28.lecture14.qestion05;

//Класс SimpleWorker получает задачи от объекта класса MyThreadPool и выполняет их до тех пор,
// пока переменная shout не станет true
public class SimpleWorker implements Worker {

    private static int counter = -1;

    private final MyThreadPool queue;
    private final String name;

    static boolean shout;

    public SimpleWorker(MyThreadPool queue) {
        counter++;
        name = "Работник №" + counter;
        System.out.printf("%s создан%n", name);
        this.queue = queue;
        //this.shout = false;
    }

    public void run() {
        while (!shout) {
            System.out.printf("%s ожидает задание%n", name);
            Task task = queue.take();
            System.out.printf("%s получил новое задание.%n", name);
            task.execute();
            System.out.printf("%s выполнил задание.%n", name);
        }
    }
}