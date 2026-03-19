package com.javarush.task.task30.task3008;

import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketAddress;

//Класс соединения между клиентом и сервером
//выполняет роль обертки над классом java.net.Socket
public class Connection implements Closeable {

    private final Socket socket;
    private final ObjectOutputStream out;
    private final ObjectInputStream in;

    public Connection(Socket socket) throws IOException {
        this.socket = socket;
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    //Метод void send(Message message) throws IOException.
    //Записывает (сериализует) сообщение message в ObjectOutputStream.
    //Этот метод вызывается из нескольких потоков.
    public void send(Message message) throws IOException {
        synchronized (out) {
            out.writeObject(message);
        }
    }

    //Метод Message receive() throws IOException, ClassNotFoundException.
    //Он читает (десериализует) данные из ObjectInputStream.
    //Этот метод вызывается из нескольких потоков.
    public Message receive() throws IOException, ClassNotFoundException {
        synchronized (in) {
            return (Message) in.readObject();
        }
    }

    //Метод SocketAddress getRemoteSocketAddress(), возвращает удаленный адрес сокетного соединения.
    public SocketAddress getRemoteSocketAddress() {
        return socket.getRemoteSocketAddress();
    }

    //Метод void close() throws IOException, закрывает все ресурсы класса.
    @Override
    public void close() throws IOException {
        if (in != null) {
            in.close();
        }
        if (out != null) {
            out.close();
        }
        if (socket != null) {
            socket.close();
        }
    }
}





























