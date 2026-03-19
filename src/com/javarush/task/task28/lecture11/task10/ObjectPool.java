package com.javarush.task.task28.lecture11.task10;

import java.util.concurrent.ConcurrentHashMap;

// Java program to illustrate
// Object Pool Design Pattern
abstract class ObjectPool<T> {
    long deadTime;
    ConcurrentHashMap<T, Long> lock;
    ConcurrentHashMap<T, Long> unlock;

    ObjectPool() {
        deadTime = 50000; // 50 seconds
        lock = new ConcurrentHashMap<>();
        unlock = new ConcurrentHashMap<>();
    }

    abstract T create();

    abstract boolean validate(T o);

    abstract void dead(T o);

    //Метод takeOut() выдает объект из пула
        synchronized T takeOut() {
        long now = System.currentTimeMillis();
        T t;
        if (unlock.size() > 0) {
            for (T value : unlock.keySet()) {
                t = value;
                if ((now - unlock.get(t)) > deadTime) {
                    // объект мертв
                    unlock.remove(t);
                    dead(t);
                    t = null;
                } else {
                    if (validate(t)) {
                        unlock.remove(t);
                        lock.put(t, now);
                        return (t);
                    } else {
                        // объект не прошел проверку
                        unlock.remove(t);
                        dead(t);
                        t = null;
                    }
                }
            }
        }
        // нет доступных объектов, создаем новый
        t = create();
        lock.put(t, now);
        return (t);
    }

    synchronized void takeIn(T t) {
        lock.remove(t);
        unlock.put(t, System.currentTimeMillis());
    }
}