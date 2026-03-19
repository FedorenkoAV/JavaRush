package com.javarush.task.task24.task2413;

/**
 * Класс-холст для отрисовки.
 */
public class Canvas {
    //ширина и высота
    private int width;
    private int height;
    //матрица, где рисуем. символ - это цвет.
    private char[][] matrix;

    public Canvas(int width, int height) {
        this.width = width;
        this.height = height;
        this.matrix = new char[height + 2][width + 2];
    }

    /**
     * Очищаем холст
     */
    void clear() {
        matrix = new char[height + 2][width + 2];
    }

    /**
     * Печатаем переданную фигуру в указанных координатах цветом c.
     * Если переданный массив содержит единицы, то на холсте им будут соответствовать символы - с.
     */
    void drawMatrix(double x, double y, int[][] matrix, char c) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] != 0) {
                    setPoint(x + j, y + i, c);
                }
            }
        }
    }

    /**
     * Ставим одну точку на холсте с координатами (x,y) и цветом - c.
     */
    void setPoint(double x, double y, char c) {
        if (x < 0 || y < 0 || y >= matrix.length || x >= matrix[0].length) {
            return;
        }
        matrix[Math.round((float) y)][Math.round((float) x)] = c;
    }

    /**
     * Печатаем содержимое холста на экран.
     */
//    void print() {
//        System.out.println();
//
//        for (char[] chars : matrix) {
//            for (char aChar : chars) {
//                System.out.print(" ");
//                System.out.print(aChar);
//                System.out.print(" ");
//            }
//            System.out.println();
//        }
//
////        System.out.println();
////        System.out.println();
////        System.out.println();
//    }

    public void print() {
        if (KeyboardObserver.frame != null) {
            KeyboardObserver.frame.setContentPane(new Layer(matrix));
            KeyboardObserver.frame.setVisible(true);
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public char[][] getMatrix() {
        return matrix;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setMatrix(char[][] matrix) {
        this.matrix = matrix;
    }
}


























