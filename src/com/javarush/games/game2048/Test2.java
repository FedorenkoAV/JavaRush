package com.javarush.games.game2048;

import java.util.Arrays;

public class Test2 {
    private static final int SIDE = 4;
    static int[][] gameField = {
            {2, 4, 8, 16},
            {32, 16, 64, 128},
            {256, 512, 1024, 512},
            {64, 128, 64, 64}
    };
    public static void main(String[] args) {
        System.out.println(canUserMove());

    }

    private static boolean canUserMove() {
        boolean nullCounter = false;
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                if (gameField[i][j] == 0) {
                    nullCounter = true;
                    System.out.println(i + ", " + j + " = 0");
                    break;
                }
            }
        }
        if (nullCounter) {
            return true;
        } else {
            for (int i = 0; i < SIDE; i++) {
                for (int j = 0; j < SIDE; j++) {
                    if (j < (SIDE - 1)) {
                        if ((gameField[i][j] == gameField[i][j + 1])) {
                            System.out.println(i + ", " + j + " = " + i + ", " + (j + 1));
                            return true;
                        }
                    }
                    if (i < (SIDE - 1)) {
                        if ((gameField[i][j] == gameField[i + 1][j])) {
                            System.out.println(i + ", " + j + " = " + (i + 1) + ", " + (j));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

}
