package com.javarush.task.task32.task3205;

import java.lang.reflect.Proxy;

/* 
Создание прокси-объекта
*/

public class Solution {
    public static void main(String[] args) {
        SomeInterfaceWithMethods obj = getProxy();
        //Вызываем у прокси объекта один из методов нашего оригинального объекта
        obj.stringMethodWithoutArgs();
        obj.voidMethodWithIntArg(1);

        /* expected output
        stringMethodWithoutArgs in
        inside stringMethodWithoutArgs
        stringMethodWithoutArgs out
        voidMethodWithIntArg in
        inside voidMethodWithIntArg
        inside voidMethodWithoutArgs
        voidMethodWithIntArg out
        */
    }

    public static SomeInterfaceWithMethods getProxy() {

        //Создаем оригинальный объект
        SomeInterfaceWithMethodsImpl someInterfaceWithMethodsImpl = new SomeInterfaceWithMethodsImpl();

        //Получаем загрузчик класса у оригинального объекта
        ClassLoader someInterfaceWithMethodsImplClassLoader = someInterfaceWithMethodsImpl.getClass().getClassLoader();

        //Получаем все интерфейсы, которые реализует оригинальный объект
        Class[] interfaces = someInterfaceWithMethodsImpl.getClass().getInterfaces();

        //Создаем прокси нашего объекта SomeInterfaceWithMethodsImpl
        return (SomeInterfaceWithMethods) Proxy.newProxyInstance(someInterfaceWithMethodsImplClassLoader, interfaces, new CustomInvocationHandler(someInterfaceWithMethodsImpl));
    }
}
