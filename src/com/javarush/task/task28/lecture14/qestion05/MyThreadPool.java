package com.javarush.task.task28.lecture14.qestion05;

import java.util.ArrayList;
import java.util.List;

//Класс MyThreadPool создает пул работников List<Thread> workers и стартует их.
//Берет задания у потребителя Consumer и отдает их на выполнение работникам, по их запросу.
//Переопределяет метод finalize() класса Object для остановки работников.
public class MyThreadPool {

    private static final int WORKER_COUNT = 5;

    private final List<Thread> workers = new ArrayList<>(WORKER_COUNT);
    private final TaskQueue taskQueue;

    public MyThreadPool(TaskQueue taskQueue) {
        this.taskQueue = taskQueue;
        for (int i = 0; i < WORKER_COUNT; i++) {
            SimpleWorker w = new SimpleWorker(this);
            Thread t = new Thread(w);
            workers.add(t);
            //w.run();
            t.start();
        }
    }

    public synchronized Task take() {
        Task t = taskQueue.take();
        return t;
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
        SimpleWorker.shout = true;
    }
}