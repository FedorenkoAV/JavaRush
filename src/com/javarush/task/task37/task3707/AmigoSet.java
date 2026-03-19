package com.javarush.task.task37.task3707;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.*;

public class AmigoSet<E> extends AbstractSet<E> implements Serializable, Cloneable, Set<E> {

    private static final Object PRESENT = new Object();//это заглушка
    private transient HashMap<E, Object> map;

    public AmigoSet() {
        System.out.println("Вызван конструктор AmigoSet()");
        map = new HashMap<>();
    }

    public AmigoSet(Collection<? extends E> collection) {
        System.out.println("Вызван конструктор AmigoSet(Collection<? extends E> collection)");
        map = new HashMap<>(Math.max((int) (collection.size() / .75f) + 1, 16));
        collection.forEach(this::add);
    }

    @Override
    public boolean add(E e) {
        return map.put(e, PRESENT) == null;
    }

    @Override
    public Spliterator<E> spliterator() {
        return super.spliterator();
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return super.contains(o);
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public boolean remove(Object o) {
        return super.remove(o);
    }

    @Override
    public Object clone() throws InternalError {
        HashMap<E, Object> cloneMap = null;
        AmigoSet<E> clone;
        try {
            clone = (AmigoSet<E>) super.clone();
            clone.map = (HashMap<E, Object>) map.clone();
        } catch (Exception e) {
            throw new InternalError(e);
        }
        return clone;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        try {
            objectOutputStream.defaultWriteObject();
            Object capacity = HashMapReflectionHelper.callHiddenMethod(map, "capacity");
            objectOutputStream.writeObject(capacity);
            objectOutputStream.writeObject(HashMapReflectionHelper.callHiddenMethod(map, "loadFactor"));
            objectOutputStream.writeObject(map);
//            Set<E> keySet = map.keySet();
//            for (E e : keySet) {
//                objectOutputStream.writeObject(e);
//            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        float loadFactor;
        int capacity;
        try {
            objectInputStream.defaultReadObject();
            capacity = (int) objectInputStream.readObject();
            loadFactor = (float) objectInputStream.readObject();
            //map = new HashMap<>(capacity, loadFactor);
            map = (HashMap<E, Object>) objectInputStream.readObject();
//            while (objectInputStream.available() > 0) {
//                map.put((E) objectInputStream.readObject(), PRESENT);
//            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        System.out.println();
    }
}
