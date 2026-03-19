package com.javarush.games.game2048;

import com.javarush.engine.cell.*;

public class Game2048 extends Game {

    private static final int SIDE = 4;
    private int[][] gameField;
    private boolean isGameStopped = false;
    private int score = 0;

    @Override
    public void initialize() {
        setScreenSize(SIDE, SIDE);
        createGame();
        drawScene();
    }

    private void createGame() {
        score = 0;
        setScore(score);
        gameField = new int[SIDE][SIDE];
        createNewNumber();
        createNewNumber();
    }

    private void drawScene() {
        for (int x = 0; x < SIDE; x++) {
            for (int y = 0; y < SIDE; y++) {
                setCellColoredNumber(x, y, gameField[y][x]);
            }
        }
    }

    private void createNewNumber() {
        if (getMaxTileValue() == 2048) {
            win();
        }
        int x;
        int y;
        do {
            x = getRandomNumber(SIDE);
            y = getRandomNumber(SIDE);
        } while (gameField[y][x] != 0);
        if (getRandomNumber(10) == 9) {
            gameField[y][x] = 4;
        } else {
            gameField[y][x] = 2;
        }
    }

    private Color getColorByValue(int value) {
        Color color = Color.WHITE;
        switch (value) {
            case 0:
                break;
            case 2:
                color = Color.RED;
                break;
            case 4:
                color = Color.GREEN;
                break;
            case 8:
                color = Color.BLUE;
                break;
            case 16:
                color = Color.YELLOW;
                break;
            case 32:
                color = Color.CYAN;
                break;
            case 64:
                color = Color.VIOLET;
                break;
            case 128:
                color = Color.ORANGE;
                break;
            case 256:
                color = Color.MAGENTA;
                break;
            case 512:
                color = Color.PINK;
                break;
            case 1024:
                color = Color.PURPLE;
                break;
            case 2048:
                color = Color.LIME;
                break;
        }
        return color;
    }

    private void setCellColoredNumber(int x, int y, int value) {
        setCellValueEx(x, y, getColorByValue(value), (value == 0) ? "" : "" + value);
    }

    private boolean compressRow(int[] row) {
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
        return result;
    }

    private boolean mergeRow(int[] row) {
        boolean result = false;
        for (int i = 0; i < row.length - 1; i++) {
            if ((row[i] != 0) && (row[i] == row[i + 1])) {
                row[i] += row[i + 1];
                row[i + 1] = 0;
                score += row[i];
                setScore(score);
                result = true;
            }
        }
        return result;
    }

    public void onKeyPress(Key key) {
        if (isGameStopped) {
            if (key.equals(Key.SPACE)) {
                isGameStopped = false;
                createGame();
                drawScene();
                return;
            }
            return;
        }
        if (!canUserMove()) {
            gameOver();
            return;
        }
        switch (key) {
            case UP:
                moveUp();
                break;
            case DOWN:
                moveDown();
                break;
            case RIGHT:
                moveRight();
                break;
            case LEFT:
                moveLeft();
                break;
//            case ENTER:
//                break;

        }
        drawScene();
    }

    private void moveLeft() {
        boolean change = false;
        for (int[] row : gameField) {
            if (compressRow(row)) {
                change = true;
            }
            if (mergeRow(row)) {
                change = true;
            }
            if (compressRow(row)) {
                change = true;
            }
        }
        if (change) createNewNumber();
    }

    private void moveRight() {
        rotateClockwise();
        rotateClockwise();
        moveLeft();
        rotateClockwise();
        rotateClockwise();
    }

    private void moveUp() {
        rotateClockwise();
        rotateClockwise();
        rotateClockwise();
        moveLeft();
        rotateClockwise();
    }

    private void moveDown() {
        rotateClockwise();
        moveLeft();
        rotateClockwise();
        rotateClockwise();
        rotateClockwise();
    }

    private void rotateClockwise() {
//        int row = gameField.length; // число строк
//        int col = gameField[0].length; // число столбцов в 0 строке
        int[][] tempGameField = new int[SIDE][SIDE];
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                tempGameField[i][j] = gameField[(SIDE - 1 - j)][i];
            }
        }
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                gameField[i][j] = tempGameField[i][j];
            }
        }
    }

    private int getMaxTileValue() {
        int maxTileValue = gameField[0][0];
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                if (maxTileValue < gameField[i][j]) maxTileValue = gameField[i][j];
            }
        }
        return maxTileValue;
    }

    private void win() {
        isGameStopped = true;
        showMessageDialog(Color.ORANGE, "YOU WIN", Color.WHITE, 60);
    }

    private void gameOver() {
        isGameStopped = true;
        showMessageDialog(Color.ORANGE, "GAME OVER", Color.WHITE, 60);
    }

    private boolean canUserMove() {
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                if (gameField[i][j] == 0) {
                    return true;
                }
            }
        }
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                if (j < (SIDE - 1)) {
                    if ((gameField[i][j] == gameField[i][j + 1])) {
                        return true;
                    }
                }
                if (i < (SIDE - 1)) {
                    if ((gameField[i][j] == gameField[i + 1][j])) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

}
