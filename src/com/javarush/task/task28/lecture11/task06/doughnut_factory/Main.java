package com.javarush.task.task28.lecture11.task06.doughnut_factory;

import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut.Doughnut;
import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut_factory.DoughnutFactory;
import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut_factory.DoughnutTypes;

public class Main {
    public static void main(String[] args) {
        DoughnutFactory factory = new DoughnutFactory();

        Doughnut cherry = factory.getDoughnut(DoughnutTypes.CHERRY);
        Doughnut chocolate = factory.getDoughnut(DoughnutTypes.CHOCOLATE);
        Doughnut almond = factory.getDoughnut(DoughnutTypes.ALMOND);

        cherry.eat();
        chocolate.eat();
        almond.eat();
    }
}
