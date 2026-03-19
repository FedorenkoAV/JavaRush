package com.javarush.task.task28.lecture11.task06.logistics_app.logistics;

import com.javarush.task.task28.lecture11.task06.logistics_app.transport.Ship;
import com.javarush.task.task28.lecture11.task06.logistics_app.transport.Transport;

public class SeaLogistics extends Logistic{

    @Override
    public Transport createTransport() {
        return new Ship();
    }
}
