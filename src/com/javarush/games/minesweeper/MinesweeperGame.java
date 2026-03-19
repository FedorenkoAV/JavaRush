package com.javarush.games.minesweeper;

import com.javarush.engine.cell.*;
//import com.sun.jdi.connect.Connector;

import java.util.ArrayList;
import java.util.List;

public class MinesweeperGame extends Game {
    private static final int SIDE = 20;
    private static final String MINE = "\uD83D\uDCA3";
    private static final String FLAG = "\uD83D\uDEA9";
    private GameObject[][] gameField = new GameObject[SIDE][SIDE];
    private int countMinesOnField;
    private int countFlags;
    private int countClosedTiles  = SIDE * SIDE;
    private int score;
//    private int lives = 3;
    private boolean isGameStopped;

    @Override
    public void initialize() {
        setScreenSize(SIDE, SIDE);
//        showCoordinates(true);
        createGame();
    }



    private void createGame() {
        for (int y = 0; y < SIDE; y++) {
            for (int x = 0; x < SIDE; x++) {
                boolean isMine = getRandomNumber(4) < 1;
                if (isMine) {
                    countMinesOnField++;
                }
                gameField[y][x] = new GameObject(x, y, isMine);
                setCellColor(x, y, Color.ORANGE);
                setCellValue(x, y, "");
            }
        }
        countMineNeighbors();
        countFlags = countMinesOnField;
//        setLives(lives);
//        isGameStopped = false;
    }

    private void countMineNeighbors() {
        for (int i = 0; i < SIDE; i++) {
            for (int j = 0; j < SIDE; j++) {
                if (!gameField[i][j].isMine) {
                    List<GameObject> result = getNeighbors(gameField[i][j]);
                    for (GameObject go : result) {
                        if (go.isMine) {
                            gameField[i][j].countMineNeighbors++;
                        }
                    }
                }
            }
        }
    }

    private void openTile(int x, int y) {
        if (x < 0 || y < 0) {
            return;
        }
        if (x >= gameField[0].length || y >= gameField.length) {
            return;
        }
        if (gameField[y][x].isOpen) {
            return;
        }
        if (gameField[y][x].isFlag) {
            return;
        }
        if (isGameStopped) {
            return;
        }
        gameField[y][x].isOpen = true;
        countClosedTiles--;
        if (gameField[y][x].isMine) {
            setCellValueEx(x, y, Color.RED, MINE);
            gameOver();
        } else {
            if (gameField[y][x].countMineNeighbors == 0) {
                List<GameObject> result = getNeighbors(gameField[y][x]);
                for (GameObject go : result) {
                    if (!go.isOpen) {
//                        go.isOpen = true;
                        openTile(go.x, go.y);
                    }
                }
                setCellValue(x, y, "");
            } else {
                setCellNumber(x, y, gameField[y][x].countMineNeighbors);
            }
            setCellColor(x, y, Color.GREEN);
            score += 5;
            setScore(score);
            if (countClosedTiles == countMinesOnField) {
                win();
            }
        }
    }

    private void markTile(int x, int y) {
        if (isGameStopped) {
            return;
        }
        if (gameField[y][x].isOpen) {
            return;
        }
        if (countFlags == 0 & !gameField[y][x].isFlag) {
            return;
        }
        if (!gameField[y][x].isFlag) {
            gameField[y][x].isFlag = true;
            countFlags--;
            setCellValue(x, y, FLAG);
            setCellColor(x, y, Color.YELLOW);
        } else {
            gameField[y][x].isFlag = false;
            countFlags++;
            setCellValue(x, y, "");
            setCellColor(x, y, Color.ORANGE);
        }

    }

    public void onMouseLeftClick(int x, int y) {
        if (isGameStopped) {
            restart();
        } else {
            openTile(x, y);
        }

    }

    public void onMouseRightClick(int x, int y) {
        markTile(x, y);
    }

    private void gameOver() {
        isGameStopped = true;
        showMessageDialog(Color.ORANGE, "Game Over", Color.WHITE, 60);
//        if (lives == 0) {
//            return;
//        }
//        lives--;
//        setLives(lives);
    }

    private void win() {
        isGameStopped = true;
        showMessageDialog(Color.ORANGE, "Победа!", Color.WHITE, 60);
    }

    private void restart() {
        isGameStopped = false;
        countClosedTiles = SIDE * SIDE;
        score = 0;
//        lives = 3;
//        setLives(lives);
        countMinesOnField = 0;
        setScore(0);
        createGame();
    }

    private List<GameObject> getNeighbors(GameObject gameObject) {
        List<GameObject> result = new ArrayList<>();
        for (int y = gameObject.y - 1; y <= gameObject.y + 1; y++) {
            for (int x = gameObject.x - 1; x <= gameObject.x + 1; x++) {
                if (y < 0 || y >= SIDE) {
                    continue;
                }
                if (x < 0 || x >= SIDE) {
                    continue;
                }
                if (gameField[y][x] == gameObject) {
                    continue;
                }
                result.add(gameField[y][x]);
            }
        }
        return result;
    }
}
