package com.javarush.task.task35.task3513;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

//Класс Controller следит за нажатием клавиш во время игры.
public class Controller extends KeyAdapter {

    private Model model;
    private View view;
    private static final int WINNING_TILE = 2048;//Вес плитки при достижении которого игра считается выигранной

    public Controller(Model model) {
        this.model = model;
        view = new View(this);
    }

    //метод resetGame позволяет вернуть игровое поле в начальное состояние.
    public void resetGame(){
        model.score = 0;
        view.isGameLost = false;
        view.isGameWon = false;
        model.resetGameTiles();
    }

    public Tile[][] getGameTiles() {
        return model.getGameTiles();
    }

    public int getScore() {
        return model.score;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            resetGame();
            view.repaint();
            return;
        }
        if(!model.canMove()) {
           view.isGameLost = true;
        }
        if (view.isGameLost || view.isGameWon) {
            view.repaint();
            return;
        }
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                model.left();
                break;
            case KeyEvent.VK_RIGHT:
                model.right();
                break;
            case KeyEvent.VK_UP:
                model.up();
                break;
            case KeyEvent.VK_DOWN:
                model.down();
                break;
            case KeyEvent.VK_Z:
                model.rollback();
                break;
            case KeyEvent.VK_R:
                model.randomMove();
                break;
            case KeyEvent.VK_A:
                model.autoMove();
                break;
        }
        if(model.maxTile == WINNING_TILE) {
            view.isGameWon = true;
        }
        view.repaint();
    }

    public View getView() {
        return view;
    }
}






























