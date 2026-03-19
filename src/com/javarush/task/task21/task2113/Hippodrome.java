package com.javarush.task.task21.task2113;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Hippodrome {

    private List<Horse> horses;
    static Hippodrome game;

    public Hippodrome(List<Horse> horses) {
        this.horses = horses;
    }

    public static void main(String[] args) {
        List<Horse> horses = new ArrayList<>();
        horses.add(new Horse("Белка", 3, 0));
        horses.add(new Horse("Стрелка", 3, 0));
        horses.add(new Horse("Боливар", 3, 0));
        game = new Hippodrome(horses);
        game.run();
//        for (Horse horse : horses) {
//            System.out.println(horse.getName() + ": " + horse.getDistance());
//        }
        game.printWinner();
    }

    public List<Horse> getHorses() {
        return horses;
    }

    //Метод run будет управлять всем этим.
    void run() {
        for (int i = 0; i < 100; i++) {
            move();
            print();
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }

    //Метод move будет управлять движением всех лошадей.
    void move() {
        for (Horse horse : horses) {
            horse.move();
        }

    }

    //Метод print отрисовывать лошадей на экран.
    void print() {
        for (Horse horse : horses) {
            horse.print();
        }
        for (int i = 0; i < 10; i++) {
            System.out.println();
        }
    }

    public Horse getWinner() {
        Horse winner = horses.get(0);
        for (int i = 1; i < horses.size(); i++) {
            Horse horse = horses.get(i);
            if (horse.getDistance() > winner.getDistance()) {
                winner = horse;
            }
        }
        return winner;
//        return horses.stream()
//                .max(Comparator.comparing(Horse::getDistance)).orElse(horses.get(0));
    }

    public void printWinner() {
        System.out.printf("Winner is %s!%n", getWinner().getName());
    }
}




















