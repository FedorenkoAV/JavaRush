package com.javarush.games.racer;

import com.javarush.engine.cell.Color;
import com.javarush.engine.cell.Game;

//Общий класс для представления игровых объектов
public class GameObject {
    public int x;//координаты верхнего левого угла объекта на игровом поле
    public int y;//координаты верхнего левого угла объекта на игровом поле
    public int width;//ширина игрового объекта
    public int height;//высота игрового объекта
    public int[][] matrix;//матрица отображения игрового объекта. Значения матрицы — порядковые номера цветов в Color

    public GameObject(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public GameObject(int x, int y, int[][] matrix) {
        this.x = x;
        this.y = y;
        this.matrix = matrix;
        width = matrix[0].length;
        height = matrix.length;
    }

    public void draw(Game game) {
        for (int i = 0; i < width; i++) {//координата x в матрице
            for (int j = 0; j < height; j++) {//координата y в матрице
                int colorIndex = matrix[j][i];//получить цвет
                game.setCellColor(x + i, y + j, Color.values()[colorIndex]);
            }
        }
    }

    //Метод isCollisionPossible проверяет возможность столкновения
    public boolean isCollisionPossible(GameObject otherGameObject) {
        if (x > otherGameObject.x + otherGameObject.width || x + width < otherGameObject.x) {
            return false;
        }

        if (y > otherGameObject.y + otherGameObject.height || y + height < otherGameObject.y) {
            return false;
        }
        return true;
    }

    public boolean isCollision(GameObject gameObject) {
        if (!isCollisionPossible(gameObject)) {
            return false;
        }

        for (int carX = 0; carX < gameObject.width; carX++) {
            for (int carY = 0; carY < gameObject.height; carY++) {
                if (gameObject.matrix[carY][carX] != 0) {
                    if (isCollision(carX + gameObject.x, carY + gameObject.y)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean isCollision(int x, int y) {
        for (int matrixX = 0; matrixX < width; matrixX++) {
            for (int matrixY = 0; matrixY < height; matrixY++) {
                if (matrix[matrixY][matrixX] != 0 && matrixX + this.x == x && matrixY + this.y == y) {
                    return true;
                }
            }
        }
        return false;
    }
}