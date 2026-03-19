package com.javarush.task.task16.task1631;

import com.javarush.task.task16.task1631.common.ImageReader;
import com.javarush.task.task16.task1631.common.ImageTypes;

/*
Фабрика — это шаблон проектирования, который помогает решить проблему создания различных объектов в зависимости
от некоторых условий.

Шаблон проектирования Фабрика позволяет управлять созданием объектов.
в нашем приложении есть некоторый класс (интерфейс ImageReader), у которого есть множество наследников,
и необходимо создавать экземпляр определенного класса в зависимости от некоторых условий.
 */

public class Solution {
    public static void main(String[] args) {
        ImageReader reader = ImageReaderFactory.getImageReader(ImageTypes.JPG);
    }
}