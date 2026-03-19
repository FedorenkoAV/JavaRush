package com.javarush.games.snake;

import com.javarush.engine.cell.*;


import java.util.ArrayList;
import java.util.List;

public class Snake {

    private static final String HEAD_SIGN = "\uD83D\uDC7E";
    private static final String BODY_SIGN = "\u26AB";

    public boolean isAlive = true;

    private List<GameObject> snakeParts = new ArrayList<>();
    private Direction direction = Direction.LEFT;

    public Snake(int x, int y) {
        snakeParts.add(new GameObject(x, y));
        snakeParts.add(new GameObject(x + 1, y));
        snakeParts.add(new GameObject(x + 2, y));
    }

    public void draw(Game game) {
        game.setCellValueEx(snakeParts.get(0).x, snakeParts.get(0).y, Color.NONE, HEAD_SIGN, isAlive ? Color.BLACK : Color.RED, 75);
        for (int i = 1; i < snakeParts.size(); i++) {
            game.setCellValueEx(snakeParts.get(i).x, snakeParts.get(i).y, Color.NONE, BODY_SIGN, isAlive ? Color.BLACK : Color.RED, 75);
        }
    }

    public void setDirection(Direction dir) {
        switch (dir) {
            case UP:
                if (direction == Direction.DOWN) return;
                break;
            case DOWN:
                if (direction == Direction.UP) return;
                break;
            case LEFT:
                if (direction == Direction.RIGHT) return;
                break;
            case RIGHT:
                if (direction == Direction.LEFT) return;
                break;
        }
        if (direction == Direction.LEFT & snakeParts.get(0).x == snakeParts.get(1).x) {
            return;
        }
        if (direction == Direction.RIGHT & snakeParts.get(0).x == snakeParts.get(1).x) {
            return;
        }
        if (direction == Direction.UP & snakeParts.get(0).y == snakeParts.get(1).y) {
            return;
        }
        if (direction == Direction.DOWN & snakeParts.get(0).y == snakeParts.get(1).y) {
            return;
        }
        direction = dir;
    }

//    public void move() {
//        GameObject newHead = createNewHead();
//        if (newHead.x < 0 || newHead.y < 0 || newHead.x >= SnakeGame.WIDTH || newHead.y >= SnakeGame.HEIGHT) {
//            isAlive = false;
//            return;
//        }
//        snakeParts.add(0, newHead);
//        removeTail();
//    }

    public void move(Apple apple) {
        GameObject newHead = createNewHead();
        if (newHead.x < 0 || newHead.y < 0 || newHead.x >= SnakeGame.WIDTH || newHead.y >= SnakeGame.HEIGHT) {
            isAlive = false;
            return;
        }
        if (checkCollision(newHead)) {
            isAlive = false;
            return;
        }
        snakeParts.add(0, newHead);
        if (newHead.x == apple.x && newHead.y == apple.y) {
            apple.isAlive =false;
            return;
        }
        removeTail();
    }

    public GameObject createNewHead() {
        GameObject newHead = null;
        int headX = snakeParts.get(0).x;
        int headY = snakeParts.get(0).y;
        switch (direction) {
            case UP:
                newHead = new GameObject(headX, headY - 1);
                break;
            case DOWN:
                newHead = new GameObject(headX, headY + 1);
                break;
            case LEFT:
                newHead = new GameObject(headX - 1, headY);
                break;
            case RIGHT:
                newHead = new GameObject(headX + 1, headY);
                break;
        }
        return newHead;
    }

    public void removeTail() {
        int snakePartsSize = snakeParts.size();
        snakeParts.remove(snakePartsSize - 1);
    }

    public boolean checkCollision (GameObject newHead) {
        for (GameObject snakePart: snakeParts) {
            if (newHead.x == snakePart.x && newHead.y == snakePart.y) {
                return true;
            }
        }
        return false;
    }

    public int getLength() {
        return snakeParts.size();
    }
}
