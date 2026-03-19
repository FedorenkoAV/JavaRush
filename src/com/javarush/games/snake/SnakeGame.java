package com.javarush.games.snake;

import com.javarush.engine.cell.*;

import java.io.InputStream;
import java.io.InputStreamReader;

public class SnakeGame extends Game {

    public static final int WIDTH = 15;
    public static final int HEIGHT = 15;
    private static final int GOAL = 28;
    private Snake snake;
    private int turnDelay;
    private int score;
    private Apple apple;
    private boolean isGameStopped;

    public void initialize() {
        setScreenSize(WIDTH, HEIGHT);
        createGame();

    }

    private void createGame() {
        snake = new Snake(WIDTH / 2, HEIGHT / 2);
        turnDelay = 300;
        setTurnTimer(turnDelay);
//        apple = new Apple(5, 5);
        score = 0;
        setScore(score);
        createNewApple();
        isGameStopped = false;
        drawScene();
    }

    private void drawScene() {
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                setCellValueEx(x, y, Color.DARKGREEN, "");
            }
        }
        snake.draw(this);
        apple.draw(this);
    }

    public void onTurn(int step) {

        snake.move(apple);
        if (!apple.isAlive) {
            createNewApple();
            score +=5;
            setScore(score);
            turnDelay -=10;
            setTurnTimer(turnDelay);
        }
        if (!snake.isAlive) {
            gameOver();
        }
        if (snake.getLength() > GOAL) {
            win();
        }
        drawScene();
    }

    public void onKeyPress(Key key) {
        switch (key) {
            case UP:
                snake.setDirection(Direction.UP);
                break;
            case DOWN:
                snake.setDirection(Direction.DOWN);
                break;
            case RIGHT:
                snake.setDirection(Direction.RIGHT);
                break;
            case LEFT:
                snake.setDirection(Direction.LEFT);
                break;
//            case ENTER:
//                break;
            case SPACE:
                if (isGameStopped) {
                    createGame();
                    break;
                }
        }
    }

    private void createNewApple() {
        do {
            apple = new Apple(getRandomNumber(WIDTH), getRandomNumber(HEIGHT));
        }
        while (snake.checkCollision(apple));

    }

    private void gameOver() {
        stopTurnTimer();
        isGameStopped = true;
        showMessageDialog(Color.ORANGE, "GAME OVER", Color.WHITE, 60);
    }

    private void win() {
        stopTurnTimer();
        isGameStopped = true;
        showMessageDialog(Color.ORANGE, "YOU WIN", Color.WHITE, 60);
    }
}
