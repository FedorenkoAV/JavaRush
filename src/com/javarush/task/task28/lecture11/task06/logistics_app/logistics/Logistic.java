package com.javarush.task.task28.lecture11.task06.logistics_app.logistics;

import com.javarush.task.task28.lecture11.task06.logistics_app.transport.Transport;

/**
 * Базовый класс фабрики. Заметьте, что "фабрика" – это всего лишь
 * дополнительная роль для класса. Он уже имеет какую-то бизнес-логику, в
 * которой требуется создание разнообразных продуктов.
 */
public abstract class Logistic {

    public void planDelivery() {
        Transport t = createTransport();
        t.deliver();
    }

    /**
     * Подклассы будут переопределять этот метод, чтобы создавать конкретные
     * объекты продуктов, разные для каждой фабрики.
     */
    public abstract Transport createTransport();
}
