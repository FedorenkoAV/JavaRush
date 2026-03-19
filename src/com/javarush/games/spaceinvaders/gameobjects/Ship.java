package com.javarush.games.spaceinvaders.gameobjects;

import com.javarush.engine.cell.Game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Класс Ship, хранит в себе общие свойства космических кораблей.
 */
public class Ship extends GameObject {

    private List<int[][]> frames;//хранит список матриц для кадров анимации крушения кораблей
    private int frameIndex;//хранит индекс текущего кадра анимации
    private boolean loopAnimation = false;//параметр isLoopAnimation, отвечает за бесконечность анимации

    public Ship(double x, double y) {
        super(x, y);
    }

    public boolean isAlive = true;

    //метод setStaticView, задает изначальную матрицу для кораблей.
    public void setStaticView(int[][] viewFrame) {
        frames = new ArrayList<>();
        frames.add(viewFrame);
        frameIndex = 0;
        setMatrix(viewFrame);
    }

    public Bullet fire() {
        return null;
    }

    public void kill() {
        isAlive = false;
    }

    //В методе setAnimatedView передаем кадры анимации
    //Он принимает массив кадров(матриц) и передает их списку frames.
//    public void setAnimatedView(int[][]...viewFrames) {
//        frames = Arrays.asList(viewFrames);
//        frameIndex = 0;
//        setMatrix(viewFrames[0]);
//    }

    public void setAnimatedView(boolean isLoopAnimation, int[][]... viewFrames) {
        frames = Arrays.asList(viewFrames);
        frameIndex = 0;
        setMatrix(viewFrames[0]);
        loopAnimation = isLoopAnimation;
    }

    //метод nextFrame чтобы переключиться на следующий кадр анимации.
    //Он устанавливает в поле matrix следующий кадр анимации, если это возможно.
    public void nextFrame() {
        frameIndex++;
//        if ((frameIndex >= frames.size()) && (!loopAnimation)) return;
        if ((frameIndex >= frames.size()) && (loopAnimation)) frameIndex = 0;
        if (frameIndex < frames.size()) {
            matrix = frames.get(frameIndex);
        }
    }

    //Также расширим функционал метода draw, переопределив его таким образом,
    // что бы он вызвал метод суперкласса для отрисовки и метод nextFrame для смены кадров анимации.
    @Override
    public void draw(Game game) {
        super.draw(game);
        nextFrame();
    }

    //Метод isVisible() возвращет false после того, как у "неживого" корабля отобразится вся анимация.
    public boolean isVisible() {
        return (isAlive) || (frameIndex < frames.size());
    }
}
