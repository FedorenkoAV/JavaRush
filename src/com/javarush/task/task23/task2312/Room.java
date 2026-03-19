package com.javarush.task.task23.task2312;

import java.awt.event.KeyEvent;
import java.util.List;

/**
 * Основной класс программы.
 */
public class Room {

    public static Room game;

    private int width;
    private int height;
    private Snake snake;
    private Mouse mouse;

    public Room(int width, int height, Snake snake) {
        this.width = width;
        this.height = height;
        this.snake = snake;
    }

    public Snake getSnake() {
        return snake;
    }

    public Mouse getMouse() {
        return mouse;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setSnake(Snake snake) {
        this.snake = snake;
    }

    public void setMouse(Mouse mouse) {
        this.mouse = mouse;
    }

    /**
     * Основной цикл программы.
     * Тут происходят все важные действия
     */
    public void run() {
        //Создаем объект "наблюдатель за клавиатурой" и стартуем его.
        KeyboardObserver keyboardObserver = new KeyboardObserver();
        keyboardObserver.start();

        //пока змея жива
        while (snake.isAlive()) {
            //"наблюдатель" содержит события о нажатии клавиш?
            if (keyboardObserver.hasKeyEvents()) {
                KeyEvent event = keyboardObserver.getEventFromTop();
                //Если равно символу 'q' - выйти из игры.
                if (event.getKeyChar() == 'q') return;

                //Если "стрелка влево" - сдвинуть фигурку влево
                if (event.getKeyCode() == KeyEvent.VK_LEFT)
                    snake.setDirection(SnakeDirection.LEFT);
                    //Если "стрелка вправо" - сдвинуть фигурку вправо
                else if (event.getKeyCode() == KeyEvent.VK_RIGHT)
                    snake.setDirection(SnakeDirection.RIGHT);
                    //Если "стрелка вверх" - сдвинуть фигурку вверх
                else if (event.getKeyCode() == KeyEvent.VK_UP)
                    snake.setDirection(SnakeDirection.UP);
                    //Если "стрелка вниз" - сдвинуть фигурку вниз
                else if (event.getKeyCode() == KeyEvent.VK_DOWN)
                    snake.setDirection(SnakeDirection.DOWN);
            }

            snake.move();   //двигаем змею
            print();        //отображаем текущее состояние игры
            sleep();        //пауза между ходами
        }

        //Выводим сообщение "Game Over"
        System.out.println("Game Over!");
    }

    /**
     * Выводим на экран текущее состояние игры
     */
//    public void print() {
//        //Создаем массив, куда будем "рисовать" текущее состояние игры
//        int[][] matrix = new int[height][width];
//        List<SnakeSection> snakeSectionList = snake.getSections();
//
//        //Рисуем голову змеи (4 - если змея мертвая)
//        matrix[snake.getY()][snake.getX()] = snake.isAlive() ? 2 : 4;
//
//        //Рисуем все кусочки змеи
//        for (int i = 1; i < snakeSectionList.size(); i++) {
//            matrix[snakeSectionList.get(i).getY()][snakeSectionList.get(i).getX()] = 1;
//        }
//
//        //Рисуем мышь
//        matrix[mouse.getY()][mouse.getX()] = 3;
//
//        //Выводим все это на экран
//        for (int[] ints : matrix) {
//            for (int anInt : ints) {
//                char ch = 0;
//                String symbol;
//                switch (anInt) {
//                    case 1:
//                        ch = 'x';
//                        symbol = " x ";
//                        break;
//                    case 2:
//                        ch = 'X';
//                        symbol = " X ";
//                        break;
//                    case 3:
//                        ch = '^';
//                        symbol = "^_^";
//                        break;
//                    case 4:
//                        symbol = "RIP";
//                        break;
//                    default:
//                        ch = '.';
//                        symbol = " . ";
//                        break;
//                }
//                System.out.print(symbol);
//            }
//            System.out.println();
//        }
//    }
    public void print() {
        if (KeyboardObserver.frame != null) {
            KeyboardObserver.frame.setContentPane(new Layer());
            KeyboardObserver.frame.setVisible(true);
        }
    }

    /**
     * Метод вызывается, когда мышь съели
     */
    public void eatMouse() {
        createMouse();
    }

    /**
     * Создает новую мышь
     */
    public void createMouse() {
        int x = (int) (Math.random() * width);
        int y = (int) (Math.random() * height);
        mouse = new Mouse(x, y);
    }

    public static void main(String[] args) {
        Snake snake = new Snake(10, 10);
        game = new Room(20, 20, snake);
        snake.setDirection(SnakeDirection.DOWN);
        game.createMouse();
        game.run();
    }

    /**
     * Программа делает паузу, длинна которой зависит от длинны змеи.
     */
    void sleep() {
        int size = snake.getSections().size();
        int pause;
        if (size < 11) {
            pause = 500 - (20 * (size - 1));
        } else if (size <= 15) {
            pause = 300 - (25 * (size - 11));
        } else {
            pause = 200;
        }
        try {
            Thread.sleep(pause);
        } catch (InterruptedException e) {
            //e.printStackTrace();
        }
    }
}















