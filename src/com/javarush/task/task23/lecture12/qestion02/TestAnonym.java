package com.javarush.task.task23.lecture12.qestion02;

public class TestAnonym {
    private static Runnable anon;
    private static Runnable anon2;
    private static Runnable anon3;
    public static void main(String[] args) {
        anon = new Runnable() {
            public void run() {
                while(true){
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        anon2 = new Runnable() {
            public void run() {
                while(true){
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        anon3 = new Runnable() {
            public void run() {
                while(true){
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        System.out.println(new TestAnonym().getClass().getName() + " - имя основного класса.");
        System.out.println(anon.getClass().getName() + " - имя анонимного класса в основном классе.");
        System.out.println(anon2.getClass().getName() + " - имя анонимного класса в основном классе.");
        System.out.println(anon3.getClass().getName() + " - имя анонимного класса в основном классе.");
        TestAnonym.InnClass inn = new TestAnonym().new InnClass();
        System.out.println(inn.getClass().getName() + " - имя внутреннего класса в основном классе.");
        System.out.println(inn.r.getClass().getName() + " - имя анонимного класса во внутреннем классе.");
        InnStaticClass isc = new InnStaticClass();
        System.out.println(isc.r.getClass().getName() + " - имя статического вложенного класса в основном классе.");
    }

    class InnClass{
        public Runnable r = new Runnable() {
            public void run() {
                System.out.println("Hello from InnClass");
            }
        };
    }
    class InnClass2{
        public Thread th = new Thread() {
            @Override
            public void run() {
                System.out.println("Hello from InnClass2");
            }
        };
    }

    static class InnStaticClass{
        public Runnable r = new Runnable() {
            public void run() {
                System.out.println("Hello from InnStaticClass");
            }
        };
    }
}