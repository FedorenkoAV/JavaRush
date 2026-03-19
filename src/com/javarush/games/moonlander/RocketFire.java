package com.javarush.games.moonlander;

import com.javarush.engine.cell.*;

import java.util.List;

//класс RocketFire отвечает за отрисовку и анимирование огня выхлопа
public class RocketFire extends GameObject {

    private List<int[][]> frames;//Список матриц шагов анимаций
    private int frameIndex;//индекс текущей матрицы-анимации
    private boolean isVisible;//видимость огня

    public RocketFire(List<int[][]> frameList) {
        super(0, 0, frameList.get(0));
        frames = frameList;
        frameIndex = 0;
        isVisible = false;
    }

    //метод nextFrame() переключает кадры для создания анимации
    // (устанавливает текущую матрицу из frames в переменную matrix)
    private void nextFrame() {
        frameIndex++;
        if (frameIndex >= frames.size()) frameIndex = 0;
        matrix = frames.get(frameIndex);
    }

    @Override
    public void draw(Game game) {
        if(!isVisible) return;
        nextFrame();
        super.draw(game);
    }

    //метод show отвечает за отображение реактивной тяги
    public void show() {
        isVisible = true;
    }

    //методы hide отвечает за скрытие реактивной тяги
    public void hide() {
        isVisible = false;
    }
}
