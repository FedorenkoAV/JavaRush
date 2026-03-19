package com.javarush.games.racer;

//Класс создающий финишную линию
public class FinishLine extends GameObject{

    private boolean isVisible = false;

    public FinishLine() {
        super(RacerGame.ROADSIDE_WIDTH, -1 * ShapeMatrix.FINISH_LINE.length, ShapeMatrix.FINISH_LINE);
    }

    public void show() {
        isVisible = true;
    }

    public void move(int boost) {
        if (!isVisible) return;
        y += boost;
    }

    //метод isCrossed(PlayerCar) для  проверки пересечения игроком финишной линии
    public boolean isCrossed(PlayerCar playerCar) {
        return playerCar.y < y;
    }
}
