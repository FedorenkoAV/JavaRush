package com.javarush.task.task32.lecture09;

import java.rmi.RemoteException;
import java.rmi.Remote;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ReverseImpl implements Reverse {

    public static final String UNIC_BINDING_NAME = "server.reverse"; // придуманное нами уникальное имя нашего удаленного объекта

    public static void main(String[] args) throws Exception {
        //создание объекта для удаленного доступа
        final ReverseImpl service = new ReverseImpl();

        //создание реестра расшареных объектов
        final Registry registry = LocateRegistry.createRegistry(2099);
        //создание "заглушки" – приемника удаленных вызовов
        // Заглушка – это специальный объект, который принимает информацию об удаленном вызове, распаковывает ее,
        // десериализует переданные параметры методов и вызывает нужный метод. Затем сериализует результат или
        // исключение, если оно было, и отсылает все это назад вызывающему.
        Remote stub = UnicastRemoteObject.exportObject(service, 0);
        //регистрация "заглушки" в реесте
        registry.bind(UNIC_BINDING_NAME, stub);

//усыпляем главный поток, иначе программа завершится
        Thread.sleep(Integer.MAX_VALUE);
    }

    @Override
    public String reverse(String str) throws RemoteException {
        return new StringBuffer(str).reverse().toString();
    }
}
