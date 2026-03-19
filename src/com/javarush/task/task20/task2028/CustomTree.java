package com.javarush.task.task20.task2028;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

/* 
Построй дерево(1)
*/

public class CustomTree extends AbstractList<String> implements Serializable, Cloneable {
    static int counter = 0;

    static class Entry<T> implements Serializable {
        String elementName;
        boolean availableToAddLeftChildren;
        boolean availableToAddRightChildren;
        Entry<T> parent;
        Entry<T> leftChild;
        Entry<T> rightChild;
        int entryIndex;

        public Entry(String elementName) {
            this.elementName = elementName;
            availableToAddLeftChildren = true;
            availableToAddRightChildren = true;
            entryIndex = counter;
            counter++;
        }

        public boolean isAvailableToAddChildren() {
            return availableToAddLeftChildren | availableToAddRightChildren;
        }
    }

    Entry<String> root;
    private final List<Entry<String>> customTree;

    public CustomTree() {
        this.root = new Entry<>("root");
        customTree = new ArrayList<>();
        customTree.add(root);
    }

    @Override
    public boolean remove(Object o) {
        if (!(o instanceof String)) {
            throw new UnsupportedOperationException();
        }
        String elementName = (String) o;
        Entry<String> entry = customTree.stream()
                .filter(e -> e.elementName.equals(elementName))
                .findFirst()
                .orElse(null);
        if (entry == null) {
            return false;
        }
        removeHeritage(entry);
        Entry<String> parent = entry.parent;
        if (parent != null) {
            if (!parent.availableToAddLeftChildren) {
                if (parent.leftChild == entry) {
                    parent.leftChild = null;
                    parent.availableToAddLeftChildren = true;
                }
            }
            if (!parent.availableToAddRightChildren) {
                if (parent.rightChild == entry) {
                    parent.rightChild = null;
                    parent.availableToAddRightChildren = true;
                }
            }
        }
        return true;
    }

    private void removeHeritage(Entry<String> entry) {
        if (!entry.availableToAddLeftChildren) {
            removeHeritage(entry.leftChild);
        }
        if (!entry.availableToAddRightChildren) {
            removeHeritage(entry.rightChild);
        }
        customTree.remove(entry);
    }

    public String getParent(String s) {
        return customTree.stream()
                .filter(e -> e.elementName.equals(s))
                .findFirst()
                .map(entry -> entry.parent.elementName)
                .orElse(null);
    }

    @Override
    public boolean add(String s) {
        Entry<String> parent = findParent();
        Entry<String> child = new Entry<>(s);
        if (parent.availableToAddLeftChildren) {
            parent.availableToAddLeftChildren = false;
            parent.leftChild = child;
        } else if (parent.availableToAddRightChildren) {
            parent.availableToAddRightChildren = false;
            parent.rightChild = child;
        } else {
            return false;
        }
        child.parent = parent;
        return customTree.add(child);
    }

    private Entry<String> findParent() {
        int minEntryIndex = Integer.MAX_VALUE;
        Entry<String> minEntry = root;
        for (Entry<String> entry : customTree) {
            if (entry.availableToAddRightChildren) {
                int currentEntryIndex = entry.entryIndex;
                if (currentEntryIndex < minEntryIndex) {
                    minEntryIndex = currentEntryIndex;
                    minEntry = entry;
                }
            }
        }
        return minEntry;
    }

    @Override
    public String get(int index) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int size() {
        return customTree.size() - 1;
    }

    @Override
    public String set(int index, String element) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void add(int index, String element) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String remove(int index) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException();
    }

    @Override
    protected void removeRange(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean addAll(int index, Collection<? extends String> c) {
        throw new UnsupportedOperationException();
    }
}
