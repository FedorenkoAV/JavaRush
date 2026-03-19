package com.javarush.games.moonlander;


import com.javarush.engine.cell.*;

public class MoonLanderGame extends Game {

    public static final int WIDTH = 64;//Ширина игрового поля
    public static final int HEIGHT = 64;//Высота игрового поля

    private Rocket rocket;//переменная ракеты
    private GameObject landscape;//переменная ландшафта
    private GameObject platform;//переменная платформы
    private boolean isUpPressed;//поля, которые ответственны за состояние клавиш
    private boolean isLeftPressed;//поля, которые ответственны за состояние клавиш
    private boolean isRightPressed;//поля, которые ответственны за состояние клавиш
    private boolean isGameStopped ;//специальное поле, которое отвечает за остановку игры
    private int score;

    @Override
    public void initialize() {
        setScreenSize(WIDTH, HEIGHT);//задать размер игрового поля
        showGrid(false);//убрать отображение сетки
        createGame();
    }

    @Override
    public void onTurn(int step) {
        rocket.move(isUpPressed, isLeftPressed, isRightPressed);
        check();
        if (score > 0) score--;
        setScore(score);
        drawScene();
    }

    @Override
    public void setCellColor(int x, int y, Color color) {
        if ((x < 0) || (WIDTH - 1 < x)) return;
        if ((y < 0) || (HEIGHT - 1 < y)) return;
        super.setCellColor(x, y, color);
    }

    @Override
    public void onKeyPress(Key key) {
        switch (key) {
            case SPACE:
                if(isGameStopped) createGame();
                break;
            case UP:
                isUpPressed = true;
                break;
            case LEFT:
                isLeftPressed = true;
                isRightPressed = false;
                break;
            case RIGHT:
                isRightPressed = true;
                isLeftPressed = false;
                break;
        }
    }

    @Override
    public void onKeyReleased(Key key) {
        switch (key) {
            case UP:
                isUpPressed = false;
                break;
            case LEFT:
                isLeftPressed = false;
                break;
            case RIGHT:
                isRightPressed = false;
                break;
        }
    }

    //Метод createGame() отвечает за создание новой игры
    private void createGame() {
        isUpPressed = false;
        isLeftPressed = false;
        isRightPressed = false;
        isGameStopped = false;
        score = 1000;
        createGameObjects();
        drawScene();
        setTurnTimer(50);//запускаем таймер с интервалом 50мс
    }

    //для отрисовки всех игровых объектов
    private void drawScene() {
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                setCellColor(x, y, Color.BLACK);
            }
        }
        rocket.draw(this);
        landscape.draw(this);
    }

    //Метод createGameObjects() создает игровые объекты
    private void createGameObjects() {
        rocket = new Rocket((WIDTH / 2), 0);//создаем ракету
        landscape = new GameObject(0, 25, ShapeMatrix.LANDSCAPE);//создаем ландшафт
        platform = new GameObject(23, MoonLanderGame.HEIGHT - 1, ShapeMatrix.PLATFORM);//создаем платформу
    }

    //Метод check проверяет пересечение координат ракеты и ландшафта
    private void check() {
        if (rocket.isCollision(landscape) && !(rocket.isCollision(platform) && rocket.isStopped())) gameOver();
        if (rocket.isCollision(platform) && rocket.isStopped()) win();
    }

    //Методы win отвечает за выигрыш
    private void win() {
        rocket.land();
        isGameStopped = true;
        showMessageDialog(Color.BLACK, "Победа!!!", Color.RED, 50);
        stopTurnTimer();
    }

    //Методы gameOver отвечает за проигрыш
    private void gameOver() {
        rocket.crash();
        isGameStopped = true;
        score = 0;
        showMessageDialog(Color.BLACK, "Гамьё овёр!!!", Color.RED, 50);
        stopTurnTimer();
    }
}
