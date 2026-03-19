package com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut_factory;

import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut.AlmondDoughnut;
import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut.CherryDoughnut;
import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut.ChocolateDoughnut;
import com.javarush.task.task28.lecture11.task06.doughnut_factory.doughnut.Doughnut;

public class DoughnutFactory {
    public Doughnut getDoughnut(DoughnutTypes type) {
        if(type == null) {
            throw new IllegalArgumentException("Wrong doughnut type:" + type);
        }
        Doughnut toReturn = null;
        switch (type) {
            case CHERRY:
                toReturn = new CherryDoughnut();
                break;
            case CHOCOLATE:
                toReturn = new ChocolateDoughnut();
                break;
            case ALMOND:
                toReturn = new AlmondDoughnut();
                break;
            default:
                throw new IllegalArgumentException("Wrong doughnut type:" + type);
        }
        return toReturn;
    }
}
