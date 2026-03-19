package com.javarush.task.task23.task2306;

public class OuterClass extends SuperOuterClass {

    static private int staticPrivateVar;
    static public int staticPublicVar;
    static protected int staticProtectedVar;
    static int staticDefaultVar;

    static private void staticPrivateMeth() {

    }

    static public void staticPublicMeth() {

    }

    static protected void staticProtectedMeth() {

    }

    static void staticDefaultMeth() {

    }

    private int privateVar;
    public int publicVar;
    protected int protectedVar;
    int defaultVar;

    private void privateMeth() {

    }

    public void publicMeth() {

    }

    protected void protectedMeth() {

    }

    void defaultMeth() {

    }

    public static class StaticInnerClass {
        void meth() {
            staticPrivateMeth();
            staticPublicMeth();
            staticProtectedMeth();
            staticDefaultMeth();

//            SuperOuterClass.staticPrivateVar = 1;
            SuperOuterClass.staticPublicVar = 1;
            SuperOuterClass.staticProtectedVar = 1;
            SuperOuterClass.staticDefaultVar = 1;


//            SuperOuterClass.staticPrivateMeth();
            SuperOuterClass.staticPublicMeth();
            SuperOuterClass.staticPublicMeth();
            SuperOuterClass.staticDefaultMeth();

            staticPrivateVar = 1;
            staticPublicVar = 2;
            staticProtectedVar = 3;
            staticDefaultVar = 4;
        }
    }

    public OuterClass() {
        //Конструктор
    }
}
