package com.javarush.task.task28.lecture11.task06.logistics_app;

import com.javarush.task.task28.lecture11.task06.logistics_app.logistics.Logistic;
import com.javarush.task.task28.lecture11.task06.logistics_app.logistics.RoadLogistics;
import com.javarush.task.task28.lecture11.task06.logistics_app.logistics.SeaLogistics;

/**
 * Демо-класс. Здесь всё сводится воедино.
 */
public class Demo {
    private static Logistic logistic;

    public static void main(String[] args) {
        configure();
        runBusinessLogic();
    }

    /**
     * Приложение создаёт определённую фабрику в зависимости от конфигурации или
     * окружения.
     */
    static void configure() {
        if (System.getProperty("os.name").equals("Windows 10")) {
            logistic = new RoadLogistics();
        } else {
            logistic = new SeaLogistics();
        }
    }

    /**
     * Весь остальной клиентский код работает с фабрикой и продуктами только
     * через общий интерфейс, поэтому для него неважно какая фабрика была
     * создана.
     */
    static void runBusinessLogic() {
        logistic.planDelivery();
    }

}
