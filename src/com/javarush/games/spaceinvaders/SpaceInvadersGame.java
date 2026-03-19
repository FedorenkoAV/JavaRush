package com.javarush.games.spaceinvaders;

import com.javarush.engine.cell.*;
import com.javarush.games.spaceinvaders.gameobjects.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SpaceInvadersGame extends Game {

    private static final int PLAYER_BULLETS_MAX = 1;//максимальное количество пуль игрока на экране

    private List<Star> stars;//Список звезд
    private List<Bullet> enemyBullets;//Список вражеских пуль
    private List<Bullet> playerBullets;//Список пуль игрока
    private EnemyFleet enemyFleet;//Вражеский флот
    private PlayerShip playerShip;
    private boolean isGameStopped;
    private int animationsCount;
    private int score;

    public static final int WIDTH = 64;//Ширина игрового поля
    public static final int HEIGHT = 64;//Высота игрового поля
    public static final int COMPLEXITY = 5;//Сложность игры

    @Override
    public void initialize() {
        setScreenSize(WIDTH, HEIGHT);
        createGame();
    }

    /*
    Для создания всех элементов игры
     */
    private void createGame() {
        score = 0;
        createStars();//Инициализируем звезды
        enemyFleet = new EnemyFleet();//Инициализируем вражеский флот
        playerShip = new PlayerShip();//Инициализируем корабль игрока
        enemyBullets = new ArrayList<>();//Инициализируем список для вражеских пуль
        playerBullets = new ArrayList<>();//Инициализируем список пуль для игрока
        isGameStopped = false;
        animationsCount = 0;
        setTurnTimer(40);
        drawScene();
    }

    /*
    Для отрисовки всех элементов игры
     */
    private void drawScene() {
        drawField();
        enemyFleet.draw(this);
        playerShip.draw(this);
        for (Bullet bullet : enemyBullets) {
            bullet.draw(this);
        }
        for (Bullet bullet : playerBullets) {
            bullet.draw(this);
        }
    }

    /*
    Для отрисовки космоса
     */
    private void drawField() {
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                setCellValueEx(x, y, Color.BLACK, "");
            }
        }
        for (Star star : stars) {//Рисуем звезды
            star.draw(this);
        }
    }

    /*
    метод, который будет заполнять список List<Star> stars новыми звездами
     */
    private void createStars() {
        stars = new ArrayList<>();
        stars.add(new Star(0.0, 0.0));
        stars.add(new Star(31.0, 0.0));
        stars.add(new Star(63.0, 0.0));
        stars.add(new Star(15.0, 15.0));
        stars.add(new Star(47.0, 15.0));
        stars.add(new Star(0.0, 31.0));
        stars.add(new Star(31.0, 31.0));
        stars.add(new Star(63.0, 31.0));
    }

    @Override
    public void onTurn(int step) {
        moveSpaceObjects(); //Корабли передвигаются на каждом такте игры, поэтому метод
        // moveSpaceObjects нужно вызывать в методе onTurn. Чтобы сразу увидеть
        // результат движения на экране, нужно вызвать метод moveSpaceObjects до
        // перерисовки экрана.
        check();
        Bullet bullet = enemyFleet.fire(this);
        if (bullet != null) enemyBullets.add(bullet);
        setScore(score);
        drawScene();
    }

    //метод moveSpaceObjects, в котором будем двигать объекты.
    private void moveSpaceObjects() {
        enemyFleet.move();
        for (Bullet bullet : enemyBullets) {
            bullet.move();
        }
        for (Bullet bullet : playerBullets) {
            bullet.move();
        }
        playerShip.move();
    }

    //Метод removeDeadBullets() удаляет потраченные пули
    private void removeDeadBullets() {
        Iterator<Bullet> iterator = enemyBullets.iterator();
        Bullet bullet;
        while (iterator.hasNext()) {
            bullet = iterator.next();
            if ((!bullet.isAlive) || (bullet.y >= (HEIGHT - 1))) iterator.remove();
        }
        iterator = playerBullets.iterator();
        while (iterator.hasNext()) {
            bullet = iterator.next();
            if ((!bullet.isAlive) || ((bullet.y + bullet.height) < 0)) iterator.remove();
        }
    }

    //Метод check() вспомогательный. Впоследствии в нем будут происходить различные проверки на каждом шаге игры
    private void check() {
        playerShip.verifyHit(enemyBullets);
        score += enemyFleet.verifyHit(playerBullets);
        removeDeadBullets();
        enemyFleet.deleteHiddenShips();
        if (enemyFleet.getBottomBorder() >= playerShip.y) playerShip.kill();
        if (enemyFleet.getShipsCount() == 0) {//Если количество оставшихся кораблей вражеского флота равно 0,
            // нужно вызвать метод stopGameWithDelay() и win() у объекта playerShip,
            // который поменяет матрицу корабля игрока на ShapeMatrix.WIN_PLAYER.
            playerShip.win();
            stopGameWithDelay();
        }
        if (!playerShip.isAlive)
            stopGameWithDelay();//если игрок "неживой", нужно начинать отсчет задержки до остановки игры, вызвав метод stopGameWithDelay
    }

    //метод stopGame при проигрыше и выигрыше останавливает игру и выводить соответствующее сообщение на экран.
    private void stopGame(boolean isWin) {
        isGameStopped = true;
        stopTurnTimer();
        if (isWin) showMessageDialog(Color.BLACK, "Победа!", Color.GREEN, 50);
        else showMessageDialog(Color.BLACK, "Гамьё овёр!!!", Color.RED, 50);
    }

    private void stopGameWithDelay() {
        animationsCount++;
        if (animationsCount >= 10) stopGame(playerShip.isAlive);
    }

    @Override
    public void onKeyPress(Key key) {
        if ((key == Key.SPACE) && (isGameStopped)) {
            createGame();
            return;
        }
        if (key == Key.LEFT) playerShip.setDirection(Direction.LEFT);
        if (key == Key.RIGHT) playerShip.setDirection(Direction.RIGHT);
        if (key == Key.SPACE) {
            Bullet bullet = playerShip.fire();
            if ((bullet != null) && (playerBullets.size() < PLAYER_BULLETS_MAX)) playerBullets.add(bullet);
        }
    }

    @Override
    public void onKeyReleased(Key key) {
        if ((key == Key.LEFT) && (playerShip.getDirection() == Direction.LEFT)) playerShip.setDirection(Direction.UP);
        if ((key == Key.RIGHT) && (playerShip.getDirection() == Direction.RIGHT)) playerShip.setDirection(Direction.UP);
    }

    @Override
    public void setCellValueEx(int x, int y, Color cellColor, String value) {
        if ((x < 0) || (WIDTH - 1 < x)) return;
        if ((y < 0) || (HEIGHT - 1 < y)) return;
        super.setCellValueEx(x, y, cellColor, value);
    }


}
