package com.javarush.task.task28.lecture11.task06.logistics_app.logistics;

import com.javarush.task.task28.lecture11.task06.logistics_app.transport.Track;
import com.javarush.task.task28.lecture11.task06.logistics_app.transport.Transport;

public class RoadLogistics extends Logistic{

    @Override
    public Transport createTransport() {
        return new Track();
    }
}
