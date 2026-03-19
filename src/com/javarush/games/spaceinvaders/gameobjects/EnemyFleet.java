package com.javarush.games.spaceinvaders.gameobjects;

import com.javarush.engine.cell.Color;
import com.javarush.engine.cell.Game;
import com.javarush.games.spaceinvaders.Direction;
import com.javarush.games.spaceinvaders.ShapeMatrix;
import com.javarush.games.spaceinvaders.SpaceInvadersGame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

//Класс EnemyFleet хранит список вражеских кораблей
public class EnemyFleet {
    private static final int ROWS_COUNT = 3;//количество рядов кораблей
    private static final int COLUMNS_COUNT = 10;//количество кораблей в ряду
    private static final int STEP = ShapeMatrix.ENEMY.length + 1;//расстояние между левыми верхними углами соседних кораблей
    private List<EnemyShip> ships; //Список кораблей противника
    private Direction direction = Direction.RIGHT;//Начально направление движения

    public EnemyFleet() {
        createShips();//создаем вражеский флот
    }

    //Метод createShips() создавает корабли и заполняет ими список ships
    private void createShips() {
        ships = new ArrayList<>();
        for (int y = 0; y < ROWS_COUNT; y++) {//y координата вражеского корабля
            for (int x = 0; x < COLUMNS_COUNT; x++) {//x координата вражеского корабля
                ships.add(new EnemyShip(x * STEP, y * STEP + 12));
            }
        }
        ships.add(new Boss(STEP * COLUMNS_COUNT / 2.0 - ShapeMatrix.BOSS_ANIMATION_FIRST.length / 2.0 - 1.0, 5.0));
    }

    public void draw(Game game) {
        for (Ship ship : ships) {
            ship.draw(game);
        }

    }

    //Метод getLeftBorder() возвращает минимальную координату x среди всех вражеских кораблей из списка ships
    private double getLeftBorder() {
        ArrayList<Double> arrayList = new ArrayList<>();
        for (Ship ship : ships) {
            arrayList.add(ship.x);
        }
        return Collections.min(arrayList);
    }

    //Метод getRightBorder() возвращает максимальное из значений (x + width) среди всех вражеских кораблей из списка ships
    private double getRightBorder() {
        ArrayList<Double> arrayList = new ArrayList<>();
        for (Ship ship : ships) {
            arrayList.add(ship.x + ship.width);
        }
        return Collections.max(arrayList);
    }

    /*
    Согласно концепции игры, чем меньше кораблей, тем выше скорость их движения по горизонтали.
    Максимальная скорость вражеских кораблей не должна превышать значение 2
     */
    private double getSpeed() {
        return Math.min(2.0, (3.0 / ships.size()));
    }

    public void move() {
        if(ships.isEmpty()) return;//Метод move() класса EnemyFleet ничего не делает, если в списке ships нет кораблей.
        double speed = getSpeed();
        boolean switchDirection = false;
        if((direction == Direction.LEFT) && (getLeftBorder() < 0)) {//Если значение поля direction равно Direction.LEFT и результат вызова метода getLeftBorder() отрицательный,
            direction = Direction.RIGHT;//полю direction необходимо установить значение Direction.RIGHT
            switchDirection = true;
        }
        if((direction == Direction.RIGHT) && (getRightBorder() > SpaceInvadersGame.WIDTH)) {//Если значение поля direction равно Direction.RIGHT и результат вызова метода getRightBorder() больше, чем (SpaceInvadersGame.WIDTH),
            direction = Direction.LEFT;//полю direction необходимо установить значение Direction.LEFT
            switchDirection = true;
        }
        for (EnemyShip ship : ships) {//У каждого объекта из списка ships
            if (switchDirection) {//Если значение поля direction было изменено,
                ship.move(Direction.DOWN, speed);//необходимо вызвать метод move(Direction, double) с параметрами: Direction.DOWN, результат вызова метода getSpeed().
            } else {//Если значение поля direction не было изменено,
                ship.move(direction, speed);//необходимо вызвать метод move(Direction, double) с параметрами: direction, результат вызова метода getSpeed()
            }
        }
    }

    public Bullet fire(Game game) {
        if (ships.isEmpty()) return null;
        if ((game.getRandomNumber(100 / SpaceInvadersGame.COMPLEXITY)) > 0) return null;//Вероятность стрельбы?
        return ships.get(game.getRandomNumber(ships.size())).fire();
    }

    //метод verifyHit проверяет, попали ли живые пули игрока в живые вражеские корабли
    public int verifyHit(List<Bullet> bullets) {
        if (bullets.size() == 0) return 0;
        int score = 0;
        for (EnemyShip enemyShip : ships) {
            for (Bullet bullet : bullets) {
                if (enemyShip.isCollision(bullet) && enemyShip.isAlive && bullet.isAlive) {
                    score += enemyShip.score;
                    enemyShip.kill();
                    bullet.kill();
                }
            }
        }
        return score;
    }

    //метод deleteHiddenShips() удаляет из списка "невидимые" корабли.
    public void deleteHiddenShips() {
        ships.removeIf(enemyShip -> !enemyShip.isVisible());
    }

    //метод getBottomBorder() определяет координаты нижней границы вражеского флота
    public  double getBottomBorder() {
        ArrayList<Double> ys = new ArrayList<>();
        for (EnemyShip enemyShip : ships) {
            ys.add(enemyShip.y + enemyShip.height);
        }
        return (ys.size() != 0) ? (Collections.max(ys)) : (0);
    }

    //getShipsCount() возвращает количество оставшихся кораблей вражеского флота.
    public int getShipsCount() {
        return ships.size();
    }


}
