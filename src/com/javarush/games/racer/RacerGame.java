package com.javarush.games.racer;

import com.javarush.engine.cell.*;
import com.javarush.games.racer.road.RoadManager;

public class RacerGame extends Game {
    public static final int WIDTH = 64;//Ширина игрового поля
    public static final int HEIGHT = 64;//Высота игрового поля
    public static final int CENTER_X = WIDTH / 2;//Значение координаты по оси x разделителтной полосы
    public static final int ROADSIDE_WIDTH = 14;//Ширина обочины

    private static final int RACE_GOAL_CARS_COUNT = 4;//Число объектов которое нужно преодолеть для победы

    private RoadMarking roadMarking;//дорожная разметка
    private PlayerCar player;//машина игрока
    private RoadManager roadManager;
    private boolean isGameStopped;//для хранения текущего состояния игры
    private FinishLine finishLine;//Финишная линия
    private ProgressBar progressBar;//панель прогресса в прохождении игры
    private int score;//система начисления очков

    //метод initialize(), задачей которого является установка начального состояния игры
    @Override
    public void initialize() {
        setScreenSize(WIDTH, HEIGHT);//задать размер игрового поля
        showGrid(false);//убрать отображение сетки
        createGame();
    }

    //для старта новой игры
    private void createGame() {
        isGameStopped = false;
        roadMarking = new RoadMarking();
        player = new PlayerCar();
        roadManager = new RoadManager();
        finishLine = new FinishLine();
        progressBar = new ProgressBar(RACE_GOAL_CARS_COUNT);
        score = 3500;
        drawScene();
        setTurnTimer(40);//запускаем таймер с интервалом 40мс
    }

    //для отрисовки всех игровых объектов
    private void drawScene() {
        drawField();//рисуем игровое поле
        roadMarking.draw(this);//рисуем разметку
        player.draw(this);//рисуем машину игрока
        roadManager.draw(this);
        finishLine.draw(this);
        progressBar.draw(this);
    }

    //для отрисовки фона игрового поля
    private void drawField() {
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                if (x == CENTER_X) setCellColor(x, y, Color.WHITE);//рисуем разделительную полосу
                else if (x >= ROADSIDE_WIDTH && x < (WIDTH - ROADSIDE_WIDTH)) setCellColor(x, y, Color.DIMGREY);//рисуем дорогу
                else setCellColor(x, y, Color.GREEN);
            }
        }
    }

    //метод moveAll() перемещает все подвижные игровые объекты
    private void moveAll() {
        roadMarking.move(player.speed);//Двигаем дорожную разметку
        roadManager.move(player.speed);//Двигаем препятствия
        player.move();//Двигаем машину игрока
        finishLine.move(player.speed);//Двигаем финишную линию
        progressBar.move(roadManager.getPassedCarsCount());
    }

    private void gameOver() {
        isGameStopped = true;
        showMessageDialog(Color.BLACK, "Гамьё овёр!!!", Color.RED, 50);
        stopTurnTimer();
        player.stop();
    }

    private void win() {
        isGameStopped = true;
        showMessageDialog(Color.BLACK, "Победа!!!", Color.RED, 50);
        stopTurnTimer();
        //player.stop();
    }

    @Override
    public void setCellColor(int x, int y, Color color) {
        if ((x < 0) || (WIDTH - 1 < x)) return;
        if ((y < 0) || (HEIGHT - 1 < y)) return;
        super.setCellColor(x, y, color);
    }

    @Override
    public void onTurn(int step) {
        if(roadManager.checkCrush(player)) {//Если столкновение, то конец игры
            gameOver();
            drawScene();
            return;
        }
        if(roadManager.getPassedCarsCount() >= RACE_GOAL_CARS_COUNT) finishLine.show();//Если трасса пройдена, то показать финишную линию
        if(finishLine.isCrossed(player)) {//Если финишная линия пересечена, то победа
            win();
            drawScene();
            return;
        }
        score -=5;
        setScore(score);
        moveAll();
        roadManager.generateNewRoadObjects(this);
        drawScene();
    }

    //В зависимости от нажатой клавиши, устанавливается соответствующее направление машине игрока
    @Override
    public void onKeyPress(Key key) {
        switch (key) {
            case SPACE:
                if (isGameStopped ) createGame();//перезапуск игры по нажатию клавиши SPACE
                break;
            case LEFT:
                player.setDirection(Direction.LEFT);
                break;
            case RIGHT:
                player.setDirection(Direction.RIGHT);
                break;
            case UP:
                player.speed = 2;//по нажатию клавиши UP увеличение скорости в 2 раза
        }
    }

    //При отпускании клавиши машина игрока перестанет смещаться
    @Override
    public void onKeyReleased(Key key) {
        switch (key) {
            case LEFT:
                if (player.getDirection().equals(Direction.LEFT)) player.setDirection(Direction.NONE);
                break;
            case RIGHT:
                if (player.getDirection().equals(Direction.RIGHT)) player.setDirection(Direction.NONE);
                break;
            case UP:
                player.speed = 1;//при отпускании клавиши UP - возвращение к начальной скорости
        }

    }
}
