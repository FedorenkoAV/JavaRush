package com.javarush.games.racer;

import com.javarush.games.racer.road.RoadManager;

//Машина игрока
public class PlayerCar extends GameObject {

    public int speed = 1;//скорость машины

    private static int playerCarHeight = ShapeMatrix.PLAYER.length;
    private Direction direction;//поле, хранящее направление движения

    //Вначале машина игрока будет находиться в третьей по счету полосе движения и
    // на одну позицию выше нижнего края игрового поля
    public PlayerCar() {
        super(RacerGame.WIDTH / 2 + 2, RacerGame.HEIGHT - playerCarHeight - 1, ShapeMatrix.PLAYER);
    }

//    public PlayerCar(int x, int y, int[][] matrix) {
//        super(x, y, matrix);
//    }


    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    //метод move(), в зависимости от направления движения, меняет координаты машины по горизонтали
    public void move() {
        if (direction == Direction.LEFT) x--;
        if (direction == Direction.RIGHT) x++;
        if (x < RoadManager.LEFT_BORDER) x = RoadManager.LEFT_BORDER;//не допустить выезд машины за пределы дороги
        if (x > RoadManager.RIGHT_BORDER - width) x = RoadManager.RIGHT_BORDER - width;//не допустить выезд машины за пределы дороги
    }

    //метод stop() заменяет матрицу игрока на ShapeMatrix.PLAYER_DEAD
    public void stop() {
        matrix = ShapeMatrix.PLAYER_DEAD;
    }
}
