package com.javarush.task.task28.lecture14.qestion05;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

//Класс TaskQueue (очередь заданий) хранит задачи
public class TaskQueue {

    private BlockingQueue<Task> taskQueue = new ArrayBlockingQueue(10);

    public Task take() {
        try {
            Task task = taskQueue.take();
            return task;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void put(Task t) {
        try {
            taskQueue.put(t);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
