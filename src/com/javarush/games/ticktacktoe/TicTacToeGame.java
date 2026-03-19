package com.javarush.games.ticktacktoe;

import com.javarush.engine.cell.*;

public class TicTacToeGame extends Game {

    int height = 7;
    int width = 7;
    private int[][] model = new int[height][width];
    private int currentPlayer;
    private boolean isGameStopped;

    @Override
    public void initialize() {
        setScreenSize(width, height);
        startGame();
        updateView();
    }

    public void startGame() {
        for (int i = 0; i < model.length; i++) {
            for (int j = 0; j < model[i].length; j++) {
                model[i][j] = 0;
            }
        }
        currentPlayer = 1;
        isGameStopped = false;
    }

    public void updateCellView(int x, int y, int value) {
        String text = " ";
        Color textColor = Color.WHITE;
        if (value == 1) {
            text = "X";
            textColor = Color.RED;
        } else if (value == 2) {
            text = "O";
            textColor = Color.BLUE;
        }
        setCellValueEx(x, y, Color.WHITE, text, textColor);
    }

    public void updateView() {
        for (int x = 0; x < model.length; x++) {
            for (int y = 0; y < model[x].length; y++) {
                updateCellView(x, y, model[x][y]);
            }
        }
    }

    public void onMouseLeftClick(int x, int y) {
        if(isGameStopped || model[x][y] != 0) {
            return;
        }
        setSignAndCheck(x, y);
        currentPlayer = 3 - currentPlayer;
        computerTurn();
        currentPlayer = 3 - currentPlayer;
    }

    public void setSignAndCheck(int x, int y) {
        model[x][y] = currentPlayer;
        updateView();
        if (checkWin(x, y, currentPlayer)) {
            isGameStopped = true;
            if (currentPlayer == 1) {
                showMessageDialog(Color.NONE, "You Win!", Color.GREEN, 75);
            } else {
                showMessageDialog(Color.NONE, "Game Over", Color.RED, 75);
            }

        } else if(!hasEmptyCell()) {
            isGameStopped = true;
            showMessageDialog(Color.NONE, " Draw!",  Color.BLUE, 75);
        }
    }

    public boolean checkWin(int x, int y, int n) {
        int counter = 0;
        for (int i = 0; i < model[x].length; i++) {
            if (model[x][i] == n) {
                counter++;
            }
        }
        if (counter == model[x].length) {
            return true;
        } else {
            counter = 0;
        }
        for (int i = 0; i < model.length; i++) {
            if (model[i][y] == n) {
                counter++;
            }
        }
        if (counter == model.length) {
            return true;
        } else {
            counter = 0;
        }
        for (int i = 0; i < model.length; i++) {
            if (model[i][i] == n) {
                counter++;
            }
        }
        if (counter == model.length) {
            return true;
        } else {
            counter = 0;
        }

        for (int i = 0; i < model.length; i++) {
            if (model[i][model.length - 1 - i] == n) {
                counter++;
            }
        }
        return counter == model.length;
    }
    public boolean hasEmptyCell() {
        for (int i = 0; i < model.length; i++) {
            for (int j = 0; j < model[i].length; j++) {
                if (model[i][j] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void onKeyPress(Key key) {
        if (key == Key.SPACE && isGameStopped) {
            startGame();
            updateView();
            return;
        }
        if (key == Key.ESCAPE) {
            startGame();
            updateView();
            return;
        }
        if (key == Key.ENTER) {

        }
    }

    public void computerTurn() {
        int xCentr = model.length / 2;
        int yCentr = model[0].length / 2;
        if (model[xCentr][yCentr] == 0) {
            setSignAndCheck(xCentr, yCentr);
            return;
        }

        for (int i = 0; i < model.length; i++) {
            for (int j = 0; j < model[i].length; j++) {
                if (model[i][j] == 0) {
                    if (checkFutureWin(i, j, currentPlayer)) {
                        setSignAndCheck(i, j);
                        return;
                    }
                }
            }
        }

        for (int i = 0; i < model.length; i++) {
            for (int j = 0; j < model[i].length; j++) {
                if (model[i][j] == 0) {
                    if (checkFutureWin(i, j, 3 - currentPlayer)) {
                        setSignAndCheck(i, j);
                        return;
                    }
                }
            }
        }

        for (int i = 0; i < model.length; i++) {
            for (int j = 0; j < model[i].length; j++) {
                if (model[i][j] == 0) {
                    setSignAndCheck(i, j);
                    return;
                }
            }
        }
    }

    public boolean checkFutureWin(int x, int y, int n) {
        if (model[x][y] != 0) {
            return false;
        }
        boolean result;
        model[x][y] = n;
        result = checkWin(x, y, n);
        model[x][y] = 0;
        return result;
    }
}