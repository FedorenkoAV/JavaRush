package com.javarush.task.task28.lecture14.qestion05;

//Класс Producer генерирует задачи
//и складывает их в очередь задач TaskQueue
public class Producer implements Worker {
    public static int DEFAULT_LOOPS = 100;

    private int loops;
    private TaskQueue taskQueue;

    public Producer(TaskQueue taskQueue, int loops) {
        this.loops = loops;
        this.taskQueue = taskQueue;
    }

    public Producer(TaskQueue taskQueue) {
        this(taskQueue, DEFAULT_LOOPS);
    }

    public void run() {
        GenTask gt = new GenTask();
        for (int i = 0; i < loops; i++) {
            Task t = gt.next();
            System.out.println("PUT " + i);
            taskQueue.put(t);

        }
    }
}