package com.javarush.games.game2048;

public class Test {
    public static void main(String[] args) {
        int[][] gameField = {
                {2, 2, 0, 2},
//                {2, 2, 2, 2},
//                {4, 2, 2, 0},
//                {0, 2, 2, 0},
//                {0, 2, 2, 2},
//                {4, 0, 4, 0}
        };

        for (int[] row : gameField) {
            System.out.print("- Было (");
            for (int i : row) {
                System.out.print(i);
            }
            System.out.print("), стало (");
            boolean result = false;
            for (int iteration = 1; iteration < row.length; iteration++) {
                for (int i = 0; i < row.length - 1; i++) {
                    if ((row[i] == 0) && (row[i + 1] != 0)) {
                        row[i] = row[i + 1];
                        row[i + 1] = 0;
                        result = true;
                    }
                }
            }
            for (int i : row) {
                System.out.print(i);
            }
            System.out.print("). Метод вернул ");
            System.out.println(result + ".");
            System.out.println();
        }

        for (int[] row : gameField) {
            System.out.print("- Было (");
            for (int i : row) {
                System.out.print(i);
            }
            System.out.print("), стало (");
            boolean result = false;
//            for (int iteration = 1; iteration < row.length; iteration++) {
            for (int i = 0; i < row.length - 1; i++) {
                if ((row[i] != 0) && (row[i] == row[i + 1])) {
                    row[i] += row[i + 1];
                    row[i + 1] = 0;
//                        i++;
                    result = true;
                }
            }
//            }
            for (int i : row) {
                System.out.print(i);
            }
            System.out.print("). Метод вернул ");
            System.out.println(result + ".");
            System.out.println();
        }

        for (int[] row : gameField) {
            System.out.print("- Было (");
            for (int i : row) {
                System.out.print(i);
            }
            System.out.print("), стало (");
            boolean result = false;
            for (int iteration = 1; iteration < row.length; iteration++) {
                for (int i = 0; i < row.length - 1; i++) {
                    if ((row[i] == 0) && (row[i + 1] != 0)) {
                        row[i] = row[i + 1];
                        row[i + 1] = 0;
                        result = true;
                    }
                }
            }
            for (int i : row) {
                System.out.print(i);
            }
            System.out.print("). Метод вернул ");
            System.out.println(result + ".");
            System.out.println();
        }
    }
}
