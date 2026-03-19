package com.javarush.games.moonlander;

import com.javarush.engine.cell.*;

public class GameObject {
    public double x;//координаты верхнего левого угла объекта на игровом поле
    public double y;//координаты верхнего левого угла объекта на игровом поле
    public int[][] matrix;//матрица отображения игрового объекта. Значения матрицы — порядковые номера цветов в Color
    public int width;//ширина игрового объекта
    public int height;//высота игрового объекта

    public GameObject(double x, double y, int[][] matrix) {
        this.x = x;
        this.y = y;
        this.matrix = matrix;
        this.width = matrix[0].length;
        this.height = matrix.length;
    }

    //метод draw, чтобы объект мог отрисовываться на игровом поле
    public void draw(Game game) {
        if (matrix == null) {
            return;
        }

        for (int i = 0; i < width; i++) {//координата x в матрице
            for (int j = 0; j < height; j++) {//координата y в матрице
                int colorIndex = matrix[j][i];//получить цвет
                game.setCellColor((int) x + i, (int) y + j, Color.values()[colorIndex]);
            }
        }
    }
}
