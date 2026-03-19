package com.javarush.task.task25.thread_group;

public class Solution {
    public static void main(String[] args) {

        ThreadGroup currentThreadGroup = Thread.currentThread().getThreadGroup();
        ThreadGroup topThreadGroup = null;

        while (currentThreadGroup != null) {
            topThreadGroup = currentThreadGroup;
            currentThreadGroup = currentThreadGroup.getParent();
        }

        System.out.println(topThreadGroup.getName());

        ThreadGroup threadGroup1 = new ThreadGroup("TG1");
        ThreadGroup threadGroup2 = new ThreadGroup("TG2");
        ThreadGroup threadGroup1a = new ThreadGroup(threadGroup1, "TG1a");
        ThreadGroup threadGroup1b = new ThreadGroup(threadGroup1a, "TG1b");
//
//        System.out.println(threadGroup1.activeCount());
//        System.out.println("ThreadGroup name: " + threadGroup1.getName());
//        System.out.println("ThreadGroup parent: " + threadGroup1.getParent().getName());
//        System.out.println();
//
//        System.out.println("ThreadGroup name: " + threadGroup1a.getName());
//        System.out.println("ThreadGroup parent: " + threadGroup1a.getParent().getName());
//        System.out.println();
//
//        System.out.println("ThreadGroup name: " + threadGroup1b.getName());
//        System.out.println("ThreadGroup parent: " + threadGroup1b.getParent().getName());
//        System.out.println();
//
//        System.out.println("ThreadGroup name: " + threadGroup1.getParent().getName());
//        System.out.println("ThreadGroup parent: " + threadGroup1.getParent().getParent().getName());
//        System.out.println();
//
//        System.out.println("ThreadGroup name: " + threadGroup1.getParent().getParent().getName());
//        System.out.println("ThreadGroup parent: " + threadGroup1.getParent().getParent().getParent().getName());
//        System.out.println();
        topThreadGroup.list();
//        new Solution().getThreadsList(topThreadGroup, "\t");

    }

    void getThreadsList(ThreadGroup threadGroup, String prefix) {
        int activeGroupCount = threadGroup.activeGroupCount();
//        System.out.println("ThreadGroup aliveGroup count: " + activeGroupCount);
        ThreadGroup[] threadGroups = new ThreadGroup[activeGroupCount];
        threadGroup.enumerate(threadGroups, false);
        for (ThreadGroup tg : threadGroups) {
            if (tg != null) {
                System.out.println(prefix + "[" + tg.getName() + "]");
                getThreadsList(tg, prefix + "\t");
                tg.list();
//                try {
//                    tg.interrupt();
//                    System.out.println("[" + tg.getName() + "]" + " interrupted");
//                } catch (SecurityException ex) {
//                    System.out.println("[" + tg.getName() + "]" + " cannot interrupt because SecurityException");
//                }
//                try {
//                    tg.destroy();
//                    System.out.println("[" + tg.getName() + "]" + " destroyed");
//                } catch (IllegalThreadStateException ex) {
//                    System.out.println("[" + tg.getName() + "]" + " cannot destroy because IllegalThreadStateException");
//
//                } catch (SecurityException ex) {
//                    System.out.println("[" + tg.getName() + "]" + " cannot destroy because SecurityException");
//                }
            }
        }
//        System.out.println();
        int activeCount = threadGroup.activeCount();
        //System.out.println("ThreadGroup alive count: " + activeCount);
        Thread[] threads = new Thread[activeCount];
        threadGroup.enumerate(threads, false);
        for (Thread th : threads) {
            if (th != null) {
                System.out.println(prefix + th.getName());
            }
        }
    }
}
