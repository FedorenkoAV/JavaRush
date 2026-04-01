package com.javarush.games.moonlander;

import com.javarush.engine.cell.*;
//import com.sun.javafx.geom.Shape;

import java.util.ArrayList;
import java.util.List;

//класс Rocket - класс описывающий посадочный лунный модуль(ракету)
public class Rocket extends GameObject {
    private double speedY = 0;//скорость движения по оси X
    private double speedX = 0;//скорость движения по оси Y
    private double boost = 0.05;//Ускорение
    private double slowdown = boost / 10;//Инерция
    private RocketFire downFire;//переменная, которая описывают нижнюю тягу
    private RocketFire leftFire;//переменная, которая описывают левую тягу
    private RocketFire rightFire;//переменная, которая описывают правую тягу

    public Rocket(double x, double y) {
        super(x, y, ShapeMatrix.ROCKET);
        List<int[][]> downFireList= new ArrayList<>();
        List<int[][]> leftFireList= new ArrayList<>();
        List<int[][]> rightFireList= new ArrayList<>();

        downFireList.add(ShapeMatrix.FIRE_DOWN_1);
        downFireList.add(ShapeMatrix.FIRE_DOWN_2);
        downFireList.add(ShapeMatrix.FIRE_DOWN_3);
        leftFireList.add(ShapeMatrix.FIRE_SIDE_1);
        leftFireList.add(ShapeMatrix.FIRE_SIDE_2);
        rightFireList.add(ShapeMatrix.FIRE_SIDE_1);
        rightFireList.add(ShapeMatrix.FIRE_SIDE_2);

        downFire = new RocketFire(downFireList);
        leftFire = new RocketFire(leftFireList);
        rightFire = new RocketFire(rightFireList);
    }

    //метод move() в нем реализуем перемещение ракеты
    public void move(boolean isUpPressed, boolean isLeftPressed, boolean isRightPressed) {
        if (isUpPressed) {
            speedY -= boost;
        } else {
            speedY += boost;
        }
        y += speedY;

        if (isLeftPressed) {
            speedX -= boost;
            x += speedX;
        } else if (isRightPressed) {
            speedX += boost;
            x += speedX;
        } else if (speedX > slowdown) {
            speedX -= slowdown;
        } else if (speedX < -slowdown) {
            speedX += slowdown;
        } else {
            speedX = 0;
        }
        x += speedX;
        checkBorders();
        switchFire(isUpPressed, isLeftPressed, isRightPressed);
    }

    private void checkBorders() {
        if (x < 0) {
            x = 0;
            speedX = 0;
        } else if (x + width > MoonLanderGame.WIDTH) {
            x = MoonLanderGame.WIDTH - width;
            speedX = 0;
        }
        if (y <= 0) {
            y = 0;
            speedY = 0;
        }
    }

    //Метод isStopped проверяет "мягкость" посадки.
    // Если ракета слишком быстро приземляется на платформу(speedY достаточно большое),
    // метод вернет false
    public boolean isStopped() {
        return speedY < 10 * boost;
    }

    //метод isCollision принимает в качестве параметра объект типа GameObject и возвращает true,
    // если ракета пересекается с этим объектом
    public boolean isCollision(GameObject object) {
        int transparent = Color.NONE.ordinal();

        for (int matrixX = 0; matrixX < width; matrixX++) {
            for (int matrixY = 0; matrixY < height; matrixY++) {
                int objectX = matrixX + (int) x - (int) object.x;
                int objectY = matrixY + (int) y - (int) object.y;

                if (objectX < 0 || objectX >= object.width || objectY < 0 || objectY >= object.height) {
                    continue;
                }

                if (matrix[matrixY][matrixX] != transparent && object.matrix[objectY][objectX] != transparent) {
                    return true;
                }
            }
        }
        return false;
    }

    //метод land отвечает за приземление ракеты
    public void land() {
        y--;
    }

    //метод меняет внешнее отображение ракеты путем замены ее матрицы при крушении
    public void crash() {
        matrix = ShapeMatrix.ROCKET_CRASH;
    }

    //метод switchFire задает координаты тяги и вызывает методы show и hide в зависимости от
    // переданного параметра
    private void switchFire(boolean isUpPressed, boolean isLeftPressed, boolean isRightPressed) {
        if (isUpPressed) {
            downFire.x = x + (width / 2);
            downFire.y = y + height;
            downFire.show();
        } else {
            downFire.hide();
        }
        if (isLeftPressed) {
            leftFire.x = x + width;
            leftFire.y = y + height;
            leftFire.show();
        } else {
            leftFire.hide();
        }
        if (isRightPressed) {
            rightFire.x = x - ShapeMatrix.FIRE_SIDE_1[0].length;
            rightFire.y = y + height;
            rightFire.show();
        } else {
            rightFire.hide();
        }
    }

    @Override
    public void draw(Game game) {
        super.draw(game);
        downFire.draw(game);
        leftFire.draw(game);
        rightFire.draw(game);
    }
}
