package com.javarush.task.task22.task2213;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Класс FigureFactory отвечает за создание объектов-фигурок.
 */
public class FigureFactory {
    /**
     * Набор из шести шаблонов для фигурок
     */
    public static final int[][][] BRICKS = {{
            {1, 1, 0, 0, 0},                          //   X X
            {0, 1, 1, 0, 0}}, {                       //

            {0, 1, 1, 0, 0},                          //     X X
            {1, 1, 0, 0, 0},                          //   X X
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0}}, {                       //

            {0, 0, 1, 0, 0},                          //     X
            {0, 0, 1, 0, 0},                          //     X
            {0, 0, 1, 0, 0},                          //     X
            {0, 0, 1, 0, 0},                          //     X
            {0, 0, 1, 0, 0}}, {                       //     X

            {1, 1, 0, 0, 0},                          //   X X
            {1, 1, 0, 0, 0},                          //   X X
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0}}, {                       //

            {1, 1, 1, 0, 0},                          //   X X X
            {0, 1, 0, 0, 0},                          //     X
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0}}, {                       //

            {0, 0, 1, 0, 0},                          //       X
            {0, 0, 1, 0, 0},                          //       X
            {0, 1, 1, 0, 0},                          //     X X
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0}}, {                       //

            {0, 0, 1, 0, 0},                          //       X
            {0, 0, 1, 0, 0},                          //       X
            {0, 0, 1, 1, 0},                          //       X X
            {0, 0, 0, 0, 0},                          //
            {0, 0, 0, 0, 0}}                          //
    };

    /**
     * Метод выбирает случайный шаблон и создает с ним новую фигурку.
     */
    public static Figure createRandomFigure(int x, int y) {
        int index = (int) (Math.random() * 6);
        Map<Integer, Color> colorsMap = new HashMap<>();
        colorsMap.put(1, Color.RED);
        colorsMap.put(2, Color.GREEN);
        colorsMap.put(3, Color.CYAN);
        colorsMap.put(4, Color.YELLOW);
        colorsMap.put(5, Color.MAGENTA);
        colorsMap.put(6, Color.BLUE);
        colorsMap.put(7, Color.ORANGE);
        return new Figure(x, y, BRICKS[index], colorsMap.get(index));
    }
}
