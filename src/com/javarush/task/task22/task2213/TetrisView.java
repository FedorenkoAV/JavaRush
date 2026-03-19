package com.javarush.task.task22.task2213;

import javax.swing.*;
import java.awt.*;

public class TetrisView extends JPanel {

    private Tetris tetris;

    public TetrisView(Tetris tetris) {
        this.tetris = tetris;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawField(g);
        drawFigure(g);
    }

    private void drawField(Graphics g) {
        int[][] field = tetris.getField().getMatrix();
        int cellSize = 30; // размер клетки

        for (int i = 0; i < tetris.getField().getHeight(); i++) {
            for (int j = 0; j < tetris.getField().getWidth(); j++) {
                if (field[i][j] == 1) {
                    g.setColor(Color.BLUE); // цвет заполненной клетки
                } else {
                    g.setColor(Color.GRAY); // цвет пустой клетки
                }
                g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
                g.setColor(Color.BLACK);
                g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }
    }

    private void drawFigure(Graphics g) {
        Figure figure = tetris.getFigure();
        int[][] matrix = figure.getMatrix();
        int cellSize = 30; // размер клетки

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 1) {
                    g.setColor(figure.getColor()); // цвет фигуры
                    g.fillRect((figure.getX() + j) * cellSize, (figure.getY() + i) * cellSize, cellSize, cellSize);
                    g.setColor(Color.BLACK);
                    g.drawRect((figure.getX() + j) * cellSize, (figure.getY() + i) * cellSize, cellSize, cellSize);
                }
            }
        }
    }
}