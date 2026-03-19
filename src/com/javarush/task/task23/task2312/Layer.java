package com.javarush.task.task23.task2312;


import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Layer extends JPanel {
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK); //Задаем цвет элементов зеленый
        g.fillRect(Room.game.getWidth() * KeyboardObserver.scale, 0, KeyboardObserver.scale, (Room.game.getWidth() * KeyboardObserver.scale) + 10);  //Рисуем прямоугольник показывающий край поля справа
        g.fillRect(0, Room.game.getHeight() * KeyboardObserver.scale, (Room.game.getHeight() * KeyboardObserver.scale) + 10, KeyboardObserver.scale); //Рисуем прямоугольник показывающий край поля снизу
        g.setColor(Color.LIGHT_GRAY); //Задаем цвет элементов зеленый
        g.fillRect(Room.game.getMouse().getX()*KeyboardObserver.scale, Room.game.getMouse().getY()*KeyboardObserver.scale, KeyboardObserver.scale, KeyboardObserver.scale); //Рисуем прямоугольник показывающий мышь
        g.setColor(Color.GREEN); //Задаем цвет элементов зеленый
        List<SnakeSection> getsection = Room.game.getSnake().getSections(); //Получаем секции змейки
        g.fillRect(getsection.get(0).getX()*KeyboardObserver.scale, getsection.get(0).getY()*KeyboardObserver.scale, KeyboardObserver.scale, KeyboardObserver.scale); //Рисуем по очереди секции змейки
        g.setColor(Color.YELLOW); //Задаем цвет элементов зеленый
        for (int i = 1; i < getsection.size(); i++) {
            g.fillRect(getsection.get(i).getX()*KeyboardObserver.scale, getsection.get(i).getY()*KeyboardObserver.scale, KeyboardObserver.scale, KeyboardObserver.scale); //Рисуем по очереди секции змейки
        }
    }
}