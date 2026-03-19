package com.javarush.task.task32.lecture09;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Reverse extends Remote {
    public String reverse(String str) throws RemoteException;
}