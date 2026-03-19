package com.javarush.task.task30.task3008;

import java.io.Serializable;

//Класс, отвечающий за пересылаемые сообщения
//Каждое сообщение имеет тип MessageType, а некоторые и дополнительные данные, например, текстовое сообщение
//содержит текст.
public class Message implements Serializable {

    private final MessageType type;//тип сообщения
    private final String data;//данные сообщения

    public Message(MessageType type) {
        this.type = type;
        this.data = null;
    }

    public Message(MessageType type, String data) {
        this.type = type;
        this.data = data;
    }

    public MessageType getType() {
        return type;
    }

    public String getData() {
        return data;
    }
}





























