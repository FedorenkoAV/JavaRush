package com.javarush.games.racer.road;

import com.javarush.engine.cell.Game;
import com.javarush.games.racer.PlayerCar;
import com.javarush.games.racer.RacerGame;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//класс RoadManager для регулировки дорожного движения
public class RoadManager {

    public static final int LEFT_BORDER = RacerGame.ROADSIDE_WIDTH;//x-координаты левой границы проезжей части
    public static final int RIGHT_BORDER = RacerGame.WIDTH - LEFT_BORDER;//x-координаты правой границы проезжей части

    private static final int FIRST_LANE_POSITION = 16;//крайняя левая позиция координат x матриц объектов-препятствий на проезжей части
    private static final int FOURTH_LANE_POSITION = 44;//крайняя правая позиция координат x матриц объектов-препятствий на проезжей части
    private static final int PLAYER_CAR_DISTANCE = 12;//промежутки между препятствиями

    private List<RoadObject> items = new ArrayList<>();//список всех текущих объектов-препятствий
    private int passedCarsCount = 0;//счетчик пройденных препятствий

    //метод createRoadObject для создания объектов-препятствий,
    // который в зависимости от полученных параметров создает и возвращает новое препятствие
    private RoadObject createRoadObject(RoadObjectType type, int x, int y) {
        if (type.equals(RoadObjectType.THORN)) return new Thorn(x, y);
        if (type.equals(RoadObjectType.DRUNK_CAR)) return new MovingCar(x, y);
        return new Car(type, x, y);
    }

    //метод addRoadObject случайным образом генерирует позицию нового препятствия и
    // добавляет его в список всех объектов-препятствий
    private void addRoadObject(RoadObjectType type, Game game) {
        int x = game.getRandomNumber(FIRST_LANE_POSITION, FOURTH_LANE_POSITION);//случайное число в пределах проезжей части
        int y = -1 * RoadObject.getHeight(type);//изначально объект располагается за пределами игрового поля, чтобы появиться плавно
        RoadObject roadObject = createRoadObject(type, x, y);
        if (!isRoadSpaceFree(roadObject)) return;
        if (roadObject != null) items.add(roadObject);

    }

    public void draw(Game game) {
        for (RoadObject item : items) {
            item.draw(game);
        }
    }

    public void move(int boost) {
        for (RoadObject item : items) {
            item.move(item.speed + boost, items);
        }
        deletePassedItems();//удаляем объекты которые вышли за пределы экрана
    }

    //метод isThornExists() для проверки есть ли на трассе шип (Thorn).
    // Должно быть не больше одного объекта Thorn одновременно.
    private boolean isThornExists() {
        for (RoadObject item : items) {
            if (item.type.equals(RoadObjectType.THORN)) return true;
        }
        return false;
    }

    //метод isMovingCarExists() для проверки есть ли на трассе машина с "пьяным" водителем.
    // Должно быть не больше одного объекта DRUNK_CAR одновременно.
    private boolean isMovingCarExists() {
        for (RoadObject item : items) {
            if (item.type.equals(RoadObjectType.DRUNK_CAR)) return true;
        }
        return false;
    }

    //Метод generateThorn() отвечает за генерацию шипов.
    //Он проверяет, есть ли на дороге шипы, и если их нет — генерирует новые с вероятностью 10%
    private void generateThorn(Game game) {
        if (game.getRandomNumber(100) < 10 && !isThornExists()) addRoadObject(RoadObjectType.THORN, game);
    }

    //Метод generateMovingCar отвечает за генерацию машины с "пьяным" водителем.
    //Он проверяет, есть ли на дороге машина с "пьяным" водителем, и если их нет — генерирует ее с вероятностью 10%
    private void generateMovingCar(Game game) {
        if (game.getRandomNumber(100) < 10 && !isMovingCarExists()) addRoadObject(RoadObjectType.DRUNK_CAR, game);
    }

    //метод generateNewRoadObjects для генерации всех препятствий
    public void generateNewRoadObjects(Game game) {
        generateThorn(game);
        generateRegularCar(game);
        generateMovingCar(game);
    }

    //метод generateRegularCar для генерации новых машин
    private void generateRegularCar(Game game) {
        int carTypeNumber = game.getRandomNumber(4);//Тип машины случайно выбирается из первых четырех элементов
        if (game.getRandomNumber(100) < 30)
            addRoadObject(RoadObjectType.values()[carTypeNumber], game);//Чтобы трасса не была слишком загружена, новая машина создаётся с вероятностью 30%
    }

    //метод deletePassedItems() удаляет объекты которые вышли за пределы экрана и
    // увеличивает счетчик пройденный объектов
    private void deletePassedItems() {
        Iterator<RoadObject> iterator = items.iterator();
        while (iterator.hasNext()) {
            RoadObject roadObject = iterator.next();
            if(roadObject.y >= RacerGame.HEIGHT) {
                if(!roadObject.type.equals(RoadObjectType.THORN)) passedCarsCount++;
                iterator.remove();
            }
        }
//        items.removeIf(roadObject -> roadObject.y >= RacerGame.HEIGHT);
    }

    //метод checkCrush проверяет, столкнулась ли машина с преградой
    public boolean checkCrush(PlayerCar playerCar) {
        for (RoadObject item : items) {
            if (item.isCollision(playerCar)) return true;
        }
        return false;
    }

    //метод isRoadSpaceFree проверяет, есть ли достаточно свободного места на дороге для размещения
    // новой машины
    private boolean isRoadSpaceFree(RoadObject object) {
        for (RoadObject item : items) {
            if (item.isCollisionWithDistance(object, PLAYER_CAR_DISTANCE)) return false;
        }
        return true;
    }

    public int getPassedCarsCount() {
        return passedCarsCount;
    }
}
